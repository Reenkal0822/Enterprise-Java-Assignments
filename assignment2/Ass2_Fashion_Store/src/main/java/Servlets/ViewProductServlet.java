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
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@WebServlet(name = "ViewProductServlet", urlPatterns = {"/ViewProductServlet"})
public class ViewProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Connection con = DatabaseConnectionServlet.getConnection();

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr>");
        out.println("<th>ID</th><th>Name</th><th>Price</th><th>Unit</th><th>Discount</th><th>Category</th><th>Stock</th><th>Action</th>");
        out.println("</tr>");

        try {
            // JOIN to get category name
            String sql = "SELECT p.product_id, p.product_name, p.price, p.unit, p.discount, " +
                         "c.category_name, p.stock " +
                         "FROM product_master p " +
                         "LEFT JOIN category_master c ON p.category_id = c.category_id";

            ResultSet rs = con.createStatement().executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("product_id");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("product_name") + "</td>");
                out.println("<td>" + rs.getDouble("price") + "</td>");
                out.println("<td>" + rs.getString("unit") + "</td>");
                out.println("<td>" + rs.getDouble("discount") + "</td>");
                out.println("<td>" + rs.getString("category_name") + "</td>");
                out.println("<td>" + rs.getInt("stock") + "</td>");
                out.println("<td>");
                out.println("<a href='UpdateProductServlet?id=" + id + "'>Update</a> | ");
                out.println("<a href='DeleteProductServlet?id=" + id + "'>Delete</a>");
                out.println("</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");
    }
}