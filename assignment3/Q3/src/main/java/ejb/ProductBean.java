/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

/**
 *
 * @author tejan
 */
@Stateless
public class ProductBean implements ProductBeanLocal {

    @Override
    public void addProduct(String name, double price, Integer stock, Integer categoryId) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO ProductMaster(product_name, price, stock, category_id) VALUES(?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, categoryId);

            ps.executeUpdate();

        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateProduct(Integer id, String name, double price, Integer stock, Integer categoryId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE ProductMaster SET product_name=?, price=?, stock=?, category_id=? WHERE product_id=?"
            );
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, categoryId);
            ps.setInt(5, id);
            ps.executeUpdate();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteProduct(Integer id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM ProductMaster WHERE product_id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<String[]> getAllProducts() {

        List<String[]> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM ProductMaster"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("product_id"),
                    rs.getString("product_name"),
                    rs.getString("price"),
                    rs.getString("stock"),
                    rs.getString("category_id")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
