/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;
import java.sql.Connection;
import java.sql.DriverManager;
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
public class CategoryBean implements CategoryBeanLocal {
    
    @Override
    public void addCategory(String name) {
        try(Connection con = DBConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO CategoryMaster(category_name) VALUES(?)"
            );
            ps.setString(1, name);
            ps.executeUpdate();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateCategory(Integer id, String name) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE CategoryMaster SET category_name=? WHERE category_id=?"
            );
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCategory(Integer id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM CategoryMaster WHERE category_id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<String[]> getAllCategories() {
        List<String[]> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM CategoryMaster"
            );
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("category_id"),
                    rs.getString("category_name")
                });
            }        
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
