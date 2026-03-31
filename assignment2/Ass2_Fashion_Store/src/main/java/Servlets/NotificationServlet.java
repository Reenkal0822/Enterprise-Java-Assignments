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
import jakarta.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@WebServlet(name = "NotificationServlet", urlPatterns = {"/NotificationServlet"})
public class NotificationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession();
        int uid = (int) session.getAttribute("user_id");

        try {

            Connection con = DatabaseConnectionServlet.getConnection();

            PreparedStatement ps = con.prepareStatement(
              "SELECT message FROM notifications WHERE user_id=? AND is_read=false"
            );

            ps.setInt(1, uid);

            ResultSet rs = ps.executeQuery();

            res.setContentType("text/html");

            while(rs.next()){
                res.getWriter().println(
                  "<div style='background:yellow;padding:10px;'>"
                  + rs.getString("message") +
                  "</div>"
                );
            }

            PreparedStatement ps2 = con.prepareStatement(
              "UPDATE notifications SET is_read=true WHERE user_id=?"
            );
            ps2.setInt(1, uid);
            ps2.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}