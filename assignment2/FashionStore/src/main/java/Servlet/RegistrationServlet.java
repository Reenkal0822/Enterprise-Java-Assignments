/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author root
 */
@WebServlet(name = "RegistrationServlet", urlPatterns = {"/RegistrationServlet"})
public class RegistrationServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet RegistrationServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RegistrationServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
             response.setContentType("text/html");
                    PrintWriter out = response.getWriter();

                    // Get form data
                    String username = request.getParameter("username");
                    String loginId = request.getParameter("login_id");
                    String password = request.getParameter("password");
                    String passQ = request.getParameter("password_question");
                    String passA = request.getParameter("password_answer");
                    String email = request.getParameter("email");
                    String phone = request.getParameter("phone");
                    String address = request.getParameter("address");
                    String city = request.getParameter("city");
                    String state = request.getParameter("state");
                    String country = request.getParameter("country");
                    String pin = request.getParameter("pin");
                    String dob = request.getParameter("dob"); 
                    try {
                        // 2️⃣ Create DB connection
                        DBConnection db = new DBConnection();
                        Connection con = db.con;

                        // 3️⃣ SQL Query
                        String sql = "INSERT INTO user_master "
                                + "(username, login_id, password, password_question, password_answer, "
                                + "email, phone, address, city, state, country, pin, dob) "
                                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        // 4️⃣ Set values
                        ps.setString(1, username);
                        ps.setString(2, loginId);
                        ps.setString(3, password);
                        ps.setString(4, passQ);
                        ps.setString(5, passA);
                        ps.setString(6, email);
                        ps.setString(7, phone);
                        ps.setString(8, address);
                        ps.setString(9, city);
                        ps.setString(10, state);
                        ps.setString(11, country);
                        ps.setString(12, pin);
                        ps.setDate(13, java.sql.Date.valueOf(dob));
                        // 5️⃣ Execute
                        int i = ps.executeUpdate();

                        if (i > 0) {
                            out.println("<h2>✅ Registration Successful</h2>");
                        } else {
                            out.println("<h2>❌ Registration Failed</h2>");
                        }
                        // 6️⃣ Close resources
                        ps.close();
                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                        out.println("<h2>Error : " + e.getMessage() + "</h2>");
                    }    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
