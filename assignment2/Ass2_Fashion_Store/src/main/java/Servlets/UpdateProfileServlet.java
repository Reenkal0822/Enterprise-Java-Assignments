/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.sql.*;
/**
 *
 * @author root
 */
@WebServlet(name = "UpdateProfileServlet", urlPatterns = {"/UpdateProfileServlet"})
public class UpdateProfileServlet extends HttpServlet {

    // SHOW OLD DATA
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            res.sendRedirect("login.html");
            return;
        }

        int userId = (int) session.getAttribute("user_id");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM user_master WHERE user_id=?"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<h2>Update Profile</h2>");

                out.println("<form action='UpdateProfileServlet' method='post'>");

                out.println("Email: <input type='email' name='email' value='" + rs.getString("email") + "'><br><br>");

                out.println("Phone: <input type='text' name='phone' value='" + rs.getString("phone") + "'><br><br>");

                out.println("Address: <textarea name='address'>" + rs.getString("address") + "</textarea><br><br>");

                out.println("City: <input type='text' name='city' value='" + rs.getString("city") + "'><br><br>");

                out.println("State: <input type='text' name='state' value='" + rs.getString("state") + "'><br><br>");

                out.println("Country: <input type='text' name='country' value='" + rs.getString("country") + "'><br><br>");

                out.println("Pin Code: <input type='text' name='pin' value='" + rs.getString("pin") + "'><br><br>");

                out.println("<input type='submit' value='Update Profile'>");

                out.println("</form>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }

    // UPDATE DATA
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            res.sendRedirect("login.html");
            return;
        }

        int userId = (int) session.getAttribute("user_id");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            String sql = "UPDATE user_master SET "
                    + "email=?, phone=?, address=?, city=?, state=?, country=?, pin=? "
                    + "WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, req.getParameter("email"));
            ps.setString(2, req.getParameter("phone"));
            ps.setString(3, req.getParameter("address"));
            ps.setString(4, req.getParameter("city"));
            ps.setString(5, req.getParameter("state"));
            ps.setString(6, req.getParameter("country"));
            ps.setString(7, req.getParameter("pin"));
            ps.setInt(8, userId);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h2>Profile Updated Successfully</h2>");
                out.println("<a href='ShopServlet'>Back to Shop</a>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}

