package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.sql.*;


@WebServlet(name = "ShopServlet", urlPatterns = {"/ShopServlet"})
public class ShopServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            res.sendRedirect("login.html");
            return;
        }

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<h2>Welcome to Fashion Store</h2>");
        // ✅ Add notification iframe here
        out.println("<iframe src='NotificationServlet' style='border:none;width:100%;height:50px;'></iframe>");
        out.println("<h3>Hello, " + session.getAttribute("username") + "</h3>");
        out.println("<a href='LogoutServlet'>Logout</a><hr>");
        out.println("<a href='ViewCartServlet'>View Cart</a><br><br>");
        out.println("<a href='UpdateProfileServlet'>Update Profile</a><br><br>");
        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM product_master");

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr>");
            out.println("<th>Product Name</th>");
            out.println("<th>Price</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");

                out.println("<td>" + rs.getString("product_name") + "</td>");
                out.println("<td>Rs. " + rs.getDouble("price") + "</td>");

                out.println("<td>");
                out.println("<a href='CartServlet?id=" + rs.getInt("product_id") + "'>Add to Cart</a>");
                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            out.println("Error loading products");
            e.printStackTrace();
        }
    }
}
