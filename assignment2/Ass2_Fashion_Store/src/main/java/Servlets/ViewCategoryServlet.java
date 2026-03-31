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
@WebServlet(name = "ViewCategoryServlet", urlPatterns = {"/ViewCategoryServlet"})
public class ViewCategoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Connection con = DatabaseConnectionServlet.getConnection();

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Action</th></tr>");

        try {
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM category_master");

            while(rs.next()){

                int id = rs.getInt("category_id");

                out.println("<tr>");
                out.println("<td>"+id+"</td>");
                out.println("<td>"+rs.getString("category_name")+"</td>");
                out.println("<td>");
                out.println("<a href='UpdateCategoryServlet?id="+id+"'>Update</a> | ");
                out.println("<a href='DeleteCategoryServlet?id="+id+"'>Delete</a>");
                out.println("</td>");
                out.println("</tr>");
            }

        } catch(Exception e){}

        out.println("</table>");
    }
}