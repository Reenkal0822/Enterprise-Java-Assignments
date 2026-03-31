/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import jakarta.ejb.Local;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author tejan
 */
@Local
public interface ProductBeanLocal {
   void addProduct(String name, double price, Integer stock, Integer categoryId);
   void updateProduct(Integer id, String name, double price, Integer stock, Integer categoryId);
   void deleteProduct(Integer id);
   List<String[]> getAllProducts();
}
