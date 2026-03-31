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
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author root
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/RegisterServlet"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Captcha Check
        HttpSession session = request.getSession();
        String realCaptcha = (String) session.getAttribute("captcha");
        String userCaptcha = request.getParameter("captcha");

        if (!userCaptcha.equals(realCaptcha)) {
            out.println("<h3>Invalid Captcha</h3>");
            return;
        }

        try {
            Connection con = DatabaseConnectionServlet.getConnection();

            String sql = "INSERT INTO user_master "
                    + "(username, login_id, password, password_question, password_answer, "
                    + "email, phone, address, city, state, country, pin, dob) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, request.getParameter("username"));
            ps.setString(2, request.getParameter("login_id"));
            ps.setString(3, request.getParameter("password"));
            ps.setString(4, request.getParameter("password_question"));
            ps.setString(5, request.getParameter("password_answer"));
            ps.setString(6, request.getParameter("email"));
            ps.setString(7, request.getParameter("phone"));
            ps.setString(8, request.getParameter("address"));
            ps.setString(9, request.getParameter("city"));
            ps.setString(10, request.getParameter("state"));
            ps.setString(11, request.getParameter("country"));
            ps.setString(12, request.getParameter("pin"));
            ps.setDate(13, Date.valueOf(request.getParameter("dob")));

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h2>Registration Successful</h2>");
                out.println("<a href='login.html'>Login Here</a>");
            } else {
                out.println("<h2>Registration Failed</h2>");
            }

        } catch (Exception e) {
            out.println("<h3>Error Occurred</h3>");
            e.printStackTrace(out);
        }
    }
}
