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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@WebServlet(name = "AdminReportServlet", urlPatterns = {"/AdminReportServlet"})
public class AdminReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            // =========================
            // STOCK REPORT
            // =========================

            out.println("<h2>Stock Report</h2>");
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Product</th><th>Stock</th></tr>");

            ResultSet rs1 = con.createStatement()
                    .executeQuery("SELECT product_name, stock FROM product_master");

            while (rs1.next()) {
                out.println("<tr>");
                out.println("<td>" + rs1.getString("product_name") + "</td>");
                out.println("<td>" + rs1.getInt("stock") + "</td>");
                out.println("</tr>");
            }

            out.println("</table><br><hr><br>");

            // =========================
            // FREQUENT CLIENT REPORT
            // =========================

            out.println("<h2>Clients Visited More Than 5 Times</h2>");
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>Username</th><th>Email</th><th>Visits</th></tr>");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT username,email,visit_count FROM user_master WHERE visit_count > 5"
            );

            ResultSet rs2 = ps.executeQuery();

            while (rs2.next()) {
                out.println("<tr>");
                out.println("<td>" + rs2.getString("username") + "</td>");
                out.println("<td>" + rs2.getString("email") + "</td>");
                out.println("<td>" + rs2.getInt("visit_count") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><a href='adminHome.html'>Back to Admin Panel</a>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error loading reports");
        }
    }
}