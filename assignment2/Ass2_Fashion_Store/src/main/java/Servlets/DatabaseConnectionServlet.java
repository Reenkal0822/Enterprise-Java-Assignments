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
import jakarta.servlet.annotation.WebServlet;
/**
 *
 * @author root
 */
@WebServlet(name = "DatabaseConnectionServlet", urlPatterns = {"/DatabaseConnectionServlet"})
public class DatabaseConnectionServlet extends HttpServlet {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fashion_store",
                "root",
                "root"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Connection con = getConnection();
        if (con != null) {
            out.println("<h2>Database Connected Successfully</h2>");
        } else {
            out.println("<h2>Database Connection Failed</h2>");
        }
    }
}
