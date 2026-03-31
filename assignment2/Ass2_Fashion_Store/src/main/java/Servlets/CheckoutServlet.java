/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.*;
import jakarta.servlet.http.*;
import java.util.ArrayList;
/**
 *
 * @author root
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/CheckoutServlet"})
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession();

        ArrayList<Integer> cartIds =
                (ArrayList<Integer>) session.getAttribute("cartIds");

        ArrayList<Integer> cartQty =
                (ArrayList<Integer>) session.getAttribute("cartQty");

        if (cartIds == null || cartIds.isEmpty()) {
            out.println("Cart Empty!");
            return;
        }

        double totalAmount = 0;
        double tax = 0;

        try {

            Connection con = DatabaseConnectionServlet.getConnection();

            // Calculate total
            for (int i = 0; i < cartIds.size(); i++) {

                int pid = cartIds.get(i);
                int qty = cartQty.get(i);

                PreparedStatement ps = con.prepareStatement(
                        "SELECT price FROM product_master WHERE product_id=?");

                ps.setInt(1, pid);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    double price = rs.getDouble("price");
                    totalAmount += price * qty;
                }
            }

            tax = totalAmount * 0.05;   // 5% tax
            double grandTotal = totalAmount + tax;

            String sessionId = session.getId();

            // Insert into order_master
            PreparedStatement psOrder = con.prepareStatement(
                    "INSERT INTO order_master(order_datetime,session_id,payment_mode,tax,total_amount,order_status) "
                    + "VALUES(NOW(),?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);

            psOrder.setString(1, sessionId);
            psOrder.setString(2, "CASH");  // default payment mode
            psOrder.setDouble(3, tax);
            psOrder.setDouble(4, grandTotal);
            psOrder.setString(5, "PENDING");

            psOrder.executeUpdate();

            ResultSet genKey = psOrder.getGeneratedKeys();
            int orderId = 0;

            if (genKey.next())
                orderId = genKey.getInt(1);

            // Insert order details
            for (int i = 0; i < cartIds.size(); i++) {

                int pid = cartIds.get(i);
                int qty = cartQty.get(i);

                PreparedStatement psProd = con.prepareStatement(
                        "SELECT price, discount FROM product_master WHERE product_id=?");

                psProd.setInt(1, pid);
                ResultSet pr = psProd.executeQuery();

                if (pr.next()) {

                    double price = pr.getDouble("price");
                    double discount = pr.getDouble("discount");

                    double subtotal = price * qty;

                    PreparedStatement psDetail = con.prepareStatement(
                            "INSERT INTO order_details(order_id,product_id,product_price,discount,quantity,subtotal) "
                            + "VALUES(?,?,?,?,?,?)");

                    psDetail.setInt(1, orderId);
                    psDetail.setInt(2, pid);
                    psDetail.setDouble(3, price);
                    psDetail.setDouble(4, discount);
                    psDetail.setInt(5, qty);
                    psDetail.setDouble(6, subtotal);

                    psDetail.executeUpdate();
                }
            }

            // Show Bill
            out.println("<h2>Bill Summary</h2>");
            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr><th>Product</th><th>Price</th><th>Qty</th><th>Subtotal</th></tr>");

            for (int i = 0; i < cartIds.size(); i++) {

                int pid = cartIds.get(i);
                int qty = cartQty.get(i);

                PreparedStatement psName = con.prepareStatement(
                        "SELECT product_name, price FROM product_master WHERE product_id=?");

                psName.setInt(1, pid);
                ResultSet rsn = psName.executeQuery();

                if (rsn.next()) {

                    double price = rsn.getDouble("price");
                    double sub = price * qty;

                    out.println("<tr>");
                    out.println("<td>" + rsn.getString("product_name") + "</td>");
                    out.println("<td>" + price + "</td>");
                    out.println("<td>" + qty + "</td>");
                    out.println("<td>" + sub + "</td>");
                    out.println("</tr>");
                }
            }

            out.println("</table>");

            out.println("<h3>Total : " + totalAmount + "</h3>");
            out.println("<h3>Tax (5%) : " + tax + "</h3>");
            out.println("<h2>Grand Total : " + grandTotal + "</h2>");

            out.println("<h3>Order Placed Successfully!</h3>");
            out.println("<a href='ShopServlet'>Continue Shopping</a>");

            // Clear cart
            session.removeAttribute("cartIds");
            session.removeAttribute("cartQty");

        } catch (Exception e) {
            out.println("Error : " + e);
        }
    }
}