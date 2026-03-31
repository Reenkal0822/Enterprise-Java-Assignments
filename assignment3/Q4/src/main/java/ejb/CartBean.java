/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateful;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author tejan
 */
@Stateful
public class CartBean implements CartBeanLocal {
    private Map<Integer, Integer> cart = new HashMap<>();

    @EJB private BookBeanLocal bookBean;

    @Override
    public void addToCart(int bookId) {
        cart.put(bookId,
            cart.getOrDefault(bookId, 0) + 1);
    }

    @Override
    public void removeFromCart(int bookId) {
        cart.remove(bookId);
    }

    @Override
    public Map<Integer, Integer> getCart() {
        return cart;
    }

    @Override
    public double getTotal() {

        double total = 0;

        for(Integer id : cart.keySet()) {
            double price = bookBean.getPrice(id);
            total += price * cart.get(id);
        }

        return total;
    }

    @Override
    public void clearCart() {
        cart.clear();
    }
}
