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
@WebServlet(name = "UpdateCategoryServlet", urlPatterns = {"/UpdateCategoryServlet"})
public class UpdateCategoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            PreparedStatement ps = con.prepareStatement(
              "SELECT * FROM category_master WHERE category_id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                PrintWriter out = res.getWriter();

                out.println("<html><body>");
                out.println("<h2>Update Category</h2>");

                out.println("<form method='post' action='UpdateCategoryServlet'>");

                out.println("<input type='hidden' name='cid' value='"+id+"'>");

                out.println("Category Name: ");
                out.println("<input type='text' name='category_name' value='"+rs.getString("category_name")+"'><br><br>");

                out.println("<input type='submit' value='Update'>");

                out.println("</form></body></html>");
            }

        } catch(Exception e){}
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            PreparedStatement ps = con.prepareStatement(
              "UPDATE category_master SET category_name=? WHERE category_id=?"
            );

            ps.setString(1, req.getParameter("category_name"));
            ps.setInt(2, Integer.parseInt(req.getParameter("cid")));

            ps.executeUpdate();

        } catch(Exception e){}

        res.sendRedirect("ViewCategoryServlet");
    }
}