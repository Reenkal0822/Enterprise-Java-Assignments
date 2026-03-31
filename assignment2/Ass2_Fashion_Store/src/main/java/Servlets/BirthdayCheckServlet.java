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
import java.time.LocalDate;

/**
 *
 * @author root
 */
@WebServlet(name = "BirthdayCheckServlet", urlPatterns = {"/BirthdayCheckServlet"})
public class BirthdayCheckServlet extends HttpServlet {

    // ✅ Static method to check birthday for all users
    public static void checkBirthday(int userId) {
        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            LocalDate today = LocalDate.now();

            // Check if today is the user's birthday
            PreparedStatement ps = con.prepareStatement(
              "SELECT user_id FROM user_master WHERE user_id=? AND DAY(dob)=? AND MONTH(dob)=?"
            );

            ps.setInt(1, userId);
            ps.setInt(2, today.getDayOfMonth());
            ps.setInt(3, today.getMonthValue());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // ✅ Insert notification if not already exists today
                PreparedStatement ps2 = con.prepareStatement(
                  "INSERT INTO notifications(user_id,message,created_date,is_read) " +
                  "SELECT ?,?,NOW(),false FROM DUAL " +
                  "WHERE NOT EXISTS (" +
                  "SELECT 1 FROM notifications WHERE user_id=? AND DATE(created_date)=CURDATE() AND message LIKE '🎉 Happy Birthday%')"
                );
                ps2.setInt(1, userId);
                ps2.setString(2, "🎉 Happy Birthday! Wish you a great day!");
                ps2.setInt(3, userId);

                ps2.executeUpdate();
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        // Keep this for manual testing if needed
        try {
            Connection con = DatabaseConnectionServlet.getConnection();
            PreparedStatement ps = con.prepareStatement(
              "SELECT user_id FROM user_master"
            );
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                checkBirthday(rs.getInt("user_id"));
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}