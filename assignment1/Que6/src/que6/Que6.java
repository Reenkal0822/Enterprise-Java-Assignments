/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que6;
import java.sql.*;
import java.util.*;
/**
 *
 * @author root
 */
public class Que6 {
static Map<Integer, List<Category>> map = new HashMap<>();

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Category_Master");

            while (rs.next()) {
                int id = rs.getInt("category_id");
                String name = rs.getString("category_name");
                Integer parent = rs.getObject("parent_category_id") == null
                        ? null
                        : rs.getInt("parent_category_id");

                Category cat = new Category(id, name, parent);

                map.computeIfAbsent(parent, k -> new ArrayList<>()).add(cat);
            }

            // Start printing from ROOT (parent = null)
            printTree(null, 0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Recursive function
    static void printTree(Integer parentId, int level) {
        List<Category> children = map.get(parentId);
        if (children == null) return;

        for (Category c : children) {
            for (int i = 0; i < level; i++) {
                System.out.print("   ");
            }
            System.out.println("├─ " + c.name);

            printTree(c.id, level + 1);
        }
    }
}

   
