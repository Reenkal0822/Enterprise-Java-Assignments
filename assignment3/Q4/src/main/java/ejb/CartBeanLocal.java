/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import jakarta.ejb.Local;
import java.util.Map;

/**
 *
 * @author tejan
 */
@Local
public interface CartBeanLocal {
    void addToCart(int bookId);
    void removeFromCart(int bookId);
    Map<Integer, Integer> getCart();
    double getTotal();
    void clearCart();
}
