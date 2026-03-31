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
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author root
 */
@WebServlet(name = "ViewCartServlet", urlPatterns = {"/ViewCartServlet"})
//public class ViewCartServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest req, HttpServletResponse res)
//            throws IOException {
//
//        res.setContentType("text/html");
//        PrintWriter out = res.getWriter();
//
//        HttpSession session = req.getSession();
//
//        ArrayList<Integer> cart =
//            (ArrayList<Integer>) session.getAttribute("cart");
//
//        out.println("<h2>Your Shopping Cart</h2>");
//
//        if (cart == null || cart.isEmpty()) {
//            out.println("Cart is empty<br>");
//            out.println("<a href='ShopServlet'>Back to Shop</a>");
//            return;
//        }
//
//        try {
//            Connection con = DatabaseConnectionServlet.getConnection();
//
//            out.println("<table border='1' cellpadding='10'>");
//            out.println("<tr>");
//            out.println("<th>Product</th>");
//            out.println("<th>Price</th>");
//            out.println("<th>Action</th>");
//            out.println("</tr>");
//
//            double total = 0;
//
//            for (int pid : cart) {
//
//                PreparedStatement ps = con.prepareStatement(
//                    "SELECT product_name, price FROM product_master WHERE product_id=?"
//                );
//
//                ps.setInt(1, pid);
//                ResultSet rs = ps.executeQuery();
//
//                if (rs.next()) {
//
//                    double price = rs.getDouble("price");
//                    total += price;
//
//                    out.println("<tr>");
//                    out.println("<td>" + rs.getString("product_name") + "</td>");
//                    out.println("<td>Rs. " + price + "</td>");
//
//                    out.println("<td>");
//                    out.println("<a href='RemoveCartServlet?id=" + pid + "'>Remove</a>");
//                    out.println("</td>");
//
//                    out.println("</tr>");
//                }
//            }
//
//            out.println("</table>");
//
//            out.println("<h3>Total Amount: Rs. " + total + "</h3>");
//
//            out.println("<a href='CheckoutServlet'>Checkout</a><br><br>");
//            out.println("<a href='ShopServlet'>Continue Shopping</a>");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}


public class ViewCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession();

        ArrayList<Integer> cartIds =
                (ArrayList<Integer>) session.getAttribute("cartIds");

        ArrayList<Integer> cartQty =
                (ArrayList<Integer>) session.getAttribute("cartQty");

        out.println("<h2>Your Shopping Cart</h2>");

        // ✅ EMPTY CART CHECK
        if (cartIds == null || cartIds.isEmpty()) {
            out.println("Cart is empty<br>");
            out.println("<a href='ShopServlet'>Back to Shop</a>");
            return;
        }

        try {

            Connection con = DatabaseConnectionServlet.getConnection();

            // ✅ TABLE START
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr>");
            out.println("<th>Product</th>");
            out.println("<th>Price</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Subtotal</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            double total = 0;

            // ✅ LOOP
            for (int i = 0; i < cartIds.size(); i++) {

                int pid = cartIds.get(i);
                int qty = cartQty.get(i);

                PreparedStatement ps = con.prepareStatement(
                        "SELECT product_name, price FROM product_master WHERE product_id=?"
                );

                ps.setInt(1, pid);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    double price = rs.getDouble("price");
                    double subtotal = price * qty;
                    total += subtotal;

                    out.println("<tr>");
                    out.println("<td>" + rs.getString("product_name") + "</td>");
                    out.println("<td>Rs. " + price + "</td>");
                    out.println("<td>");

                    out.println("<form action='UpdateCartServlet' method='get'>");

                    out.println("<input type='hidden' name='pid' value='" + pid + "'>");

                    out.println("<input type='number' name='qty' value='" + qty + "' min='1' style='width:60px;'>");

                    out.println("<input type='submit' value='Update'>");

                    out.println("</form>");

                    out.println("</td>");

                    out.println("<td>Rs. " + subtotal + "</td>");

                    out.println("<td>");
                    out.println("<a href='RemoveCartServlet?id=" + pid + "'>Remove</a>");
                    out.println("</td>");
                    out.println("</tr>");
                }
            }

            // ✅ TABLE END
            out.println("</table>");

            out.println("<h3>Total Amount: Rs. " + total + "</h3>");

            out.println("<a href='CheckoutServlet'>Checkout</a><br><br>");
            out.println("<a href='ShopServlet'>Continue Shopping</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error loading cart");
        }
    }
}

