/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import jakarta.servlet.annotation.WebServlet;
import java.sql.*;
import jakarta.servlet.http.*;
/**
 *
 * @author root
 */
@WebServlet(name = "SessionListener", urlPatterns = {"/SessionListener"})
public class SessionListener implements HttpSessionListener {

    /**
     *
     * @param se
     */
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO session_log VALUES (?, NOW())"
            );
            ps.setString(1, se.getSession().getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}