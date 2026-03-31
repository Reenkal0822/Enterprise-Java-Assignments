/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.sql.*;

@WebServlet(name = "AddProductServlet", urlPatterns = {"/AddProductServlet"})
public class AddProductServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO product_master(product_name,price,unit,discount,category_id,stock) VALUES(?,?,?,?,?,?)"
            );

            ps.setString(1, req.getParameter("product_name"));
            ps.setDouble(2, Double.parseDouble(req.getParameter("price")));
            ps.setString(3, req.getParameter("unit"));
            ps.setDouble(4, Double.parseDouble(req.getParameter("discount")));
            ps.setInt(5, Integer.parseInt(req.getParameter("cid")));
            ps.setInt(6, Integer.parseInt(req.getParameter("stock")));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to HTML form
        res.sendRedirect("addProduct.html");
    }
}