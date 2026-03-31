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
import jakarta.servlet.http.*;


/**
 *
 * @author root
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String loginId = request.getParameter("login_id");
        String password = request.getParameter("password");

        try {

            Connection con = DatabaseConnectionServlet.getConnection();

            String sql = "SELECT user_id, username FROM user_master WHERE login_id=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, loginId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int userId = rs.getInt("user_id");   // ✅ NOW userId exists

                // ✅ UPDATE VISIT COUNT
                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE user_master SET visit_count = visit_count + 1 WHERE user_id=?"
                );

                ps2.setInt(1, userId);
                ps2.executeUpdate();
                int useId = rs.getInt("user_id");
                HttpSession session = request.getSession();
                session.setAttribute("user_id", useId);
                session.setAttribute("username", rs.getString("username"));

                // Check birthday for logged-in user
                BirthdayCheckServlet.checkBirthday(userId);

                response.sendRedirect("ShopServlet");


            } else {

                response.sendRedirect("login.html?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=2");
        }
    }
}