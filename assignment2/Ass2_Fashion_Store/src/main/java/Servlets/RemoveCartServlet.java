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
import jakarta.servlet.http.*;
import java.util.ArrayList;
/**
 *
 * @author root
 */
@WebServlet(name = "RemoveCartServlet", urlPatterns = {"/RemoveCartServlet"})
public class RemoveCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession();

        ArrayList<Integer> cartIds =
            (ArrayList<Integer>) session.getAttribute("cartIds");

        ArrayList<Integer> cartQty =
            (ArrayList<Integer>) session.getAttribute("cartQty");

        int id = Integer.parseInt(req.getParameter("id"));

        for (int i = 0; i < cartIds.size(); i++) {

            if (cartIds.get(i) == id) {

                cartIds.remove(i);
                cartQty.remove(i);
                break;
            }
        }

        res.sendRedirect("ViewCartServlet");
    }
}