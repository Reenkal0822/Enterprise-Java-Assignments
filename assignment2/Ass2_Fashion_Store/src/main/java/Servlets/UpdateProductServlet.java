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
@WebServlet(name = "UpdateProductServlet", urlPatterns = {"/UpdateProductServlet"})
public class UpdateProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Connection con = DatabaseConnectionServlet.getConnection();

        try {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM product_master WHERE product_id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                res.setContentType("text/html");
                PrintWriter out = res.getWriter();

                out.println("<html><body>");
                out.println("<h2>Update Product</h2>");

                out.println("<form action='UpdateProductServlet' method='post'>");

                out.println("<input type='hidden' name='pid' value='"+id+"'>");

                out.println("Name:<input type='text' name='product_name' value='"+rs.getString("product_name")+"'><br><br>");
                out.println("Price:<input type='number' name='price' value='"+rs.getDouble("price")+"'><br><br>");
                out.println("Unit:<input type='text' name='unit' value='"+rs.getString("unit")+"'><br><br>");
                out.println("Discount:<input type='number' name='discount' value='"+rs.getDouble("discount")+"'><br><br>");

                out.println("Category:<select name='cid'>");

                ResultSet cat = con.createStatement().executeQuery("SELECT * FROM category_master");
                while(cat.next()){
                    int cid = cat.getInt("category_id");
                    String selected = (cid == rs.getInt("category_id")) ? "selected" : "";
                    out.println("<option "+selected+" value='"+cid+"'>"+cat.getString("category_name")+"</option>");
                }

                out.println("</select><br><br>");

                out.println("Stock:<input type='number' name='stock' value='"+rs.getInt("stock")+"'><br><br>");

                out.println("<input type='submit' value='Update'>");

                out.println("</form></body></html>");
            }

        } catch(Exception e){ e.printStackTrace(); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            PreparedStatement ps = con.prepareStatement(
              "UPDATE product_master SET product_name=?,price=?,unit=?,discount=?,category_id=?,stock=? WHERE product_id=?"
            );

            ps.setString(1, req.getParameter("product_name"));
            ps.setDouble(2, Double.parseDouble(req.getParameter("price")));
            ps.setString(3, req.getParameter("unit"));
            ps.setDouble(4, Double.parseDouble(req.getParameter("discount")));
            ps.setInt(5, Integer.parseInt(req.getParameter("cid")));
            ps.setInt(6, Integer.parseInt(req.getParameter("stock")));
            ps.setInt(7, Integer.parseInt(req.getParameter("pid")));

            ps.executeUpdate();

        } catch(Exception e){}

        res.sendRedirect("ViewProductServlet");
    }
}