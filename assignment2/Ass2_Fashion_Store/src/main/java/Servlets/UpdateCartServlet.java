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
import java.util.ArrayList;

/**
 *
 * @author root
 */
@WebServlet(name = "UpdateCartServlet", urlPatterns = {"/UpdateCartServlet"})
public class UpdateCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int pid = Integer.parseInt(req.getParameter("pid"));
        int newQty = Integer.parseInt(req.getParameter("qty"));

        HttpSession session = req.getSession();

        ArrayList<Integer> cartIds =
                (ArrayList<Integer>) session.getAttribute("cartIds");

        ArrayList<Integer> cartQty =
                (ArrayList<Integer>) session.getAttribute("cartQty");

        if (cartIds != null) {

            for (int i = 0; i < cartIds.size(); i++) {

                if (cartIds.get(i) == pid) {

                    cartQty.set(i, newQty);   // ✅ Update quantity
                    break;
                }
            }
        }

        res.sendRedirect("ViewCartServlet");
    }
}