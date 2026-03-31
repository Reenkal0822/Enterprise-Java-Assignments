package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.util.ArrayList;

@WebServlet(name = "CartServlet", urlPatterns = {"/CartServlet"})
//public class CartServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest req, HttpServletResponse res)
//            throws IOException {
//
//        res.setContentType("text/html");
//        PrintWriter out = res.getWriter();
//
//        HttpSession session = req.getSession();
//
//        ArrayList<Integer> cart =
//                (ArrayList<Integer>) session.getAttribute("cart");
//
//        if (cart == null) {
//            cart = new ArrayList<>();
//        }
//
//        int productId = Integer.parseInt(req.getParameter("id"));
//        cart.add(productId);
//
//        session.setAttribute("cart", cart);
//
//        out.println("<h2>Item Added to Cart Successfully</h2>");
//        out.println("<a href='ShopServlet'>Back to Shop</a>");
//    }
//}





public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        HttpSession session = req.getSession();

        ArrayList<Integer> cartIds =
            (ArrayList<Integer>) session.getAttribute("cartIds");

        ArrayList<Integer> cartQty =
            (ArrayList<Integer>) session.getAttribute("cartQty");

        if (cartIds == null) {
            cartIds = new ArrayList<>();
            cartQty = new ArrayList<>();
        }

        int productId = Integer.parseInt(req.getParameter("id"));

        boolean found = false;

        for (int i = 0; i < cartIds.size(); i++) {

            if (cartIds.get(i) == productId) {

                cartQty.set(i, cartQty.get(i) + 1);
                found = true;
                break;
            }
        }

        if (!found) {
            cartIds.add(productId);
            cartQty.add(1);
        }

        session.setAttribute("cartIds", cartIds);
        session.setAttribute("cartQty", cartQty);

        res.sendRedirect("ShopServlet");
    }
}
