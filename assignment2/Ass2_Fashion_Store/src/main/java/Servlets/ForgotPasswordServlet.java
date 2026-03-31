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
@WebServlet(name = "ForgotPasswordServlet", urlPatterns = {"/ForgotPasswordServlet"})
public class ForgotPasswordServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT password FROM user_master WHERE login_id=? AND password_question=? AND password_answer=?"
            );

            ps.setString(1, req.getParameter("login_id"));
            ps.setString(2, req.getParameter("question"));
            ps.setString(3, req.getParameter("answer"));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h3>Your Password is: " + rs.getString("password") + "</h3>");
            } else {
                out.println("<h3>Invalid Details</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
