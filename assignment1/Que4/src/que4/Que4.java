/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que4;
import java.sql.Connection;
/**
 *
 * @author root
 */
public class Que4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         try {
            Connection con = DBConnection.getConnection();
            System.out.println("Database connected successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }
}
