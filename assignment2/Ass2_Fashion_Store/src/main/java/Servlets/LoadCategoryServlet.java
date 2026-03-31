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
@WebServlet(name = "LoadCategoryServlet", urlPatterns = {"/LoadCategoryServlet"})
public class LoadCategoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT category_id, category_name FROM category_master");

            while (rs.next()) {
                int id = rs.getInt("category_id");
                String name = rs.getString("category_name");
                out.println("<option value='" + id + "'>" + name + "</option>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}