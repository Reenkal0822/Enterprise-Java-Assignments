/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import util.DBConnection;

/**
 *
 * @author tejan
 */
@Stateless
public class BookBean implements BookBeanLocal {
    
    @Override
    public List<String[]> getAllBooks() {
        List<String[]> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement("SELECT * FROM BookMaster");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                list.add(new String[]{
                    rs.getString("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("price"),
                    rs.getString("stock")
                });
            }

        } 
        catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public double getPrice(int id) {
        double price = 0;

        try(Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement("SELECT price FROM BookMaster WHERE book_id=?");

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                price = rs.getDouble("price");
            }

        } 
        catch(Exception e) {
            e.printStackTrace();
        }

        return price;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
