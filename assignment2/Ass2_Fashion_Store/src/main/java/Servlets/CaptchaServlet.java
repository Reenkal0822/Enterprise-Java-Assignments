/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.imageio.ImageIO;

/**
 *
 * @author root
 */
@WebServlet(name = "CaptchaServlet", urlPatterns = {"/CaptchaServlet"})
public class CaptchaServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int width = 150;
        int height = 50;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        Random r = new Random();

        String chars = "ABCDEFGH123456789";
        String captcha = "";

        for (int i = 0; i < 5; i++) {
            captcha += chars.charAt(r.nextInt(chars.length()));
        }

        // Save captcha in session
        HttpSession session = req.getSession();
        session.setAttribute("captcha", captcha);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.drawString(captcha, 20, 35);

        res.setContentType("image/png");
        ImageIO.write(image, "png", res.getOutputStream());
    }
}