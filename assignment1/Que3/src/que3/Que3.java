/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que3;

import java.util.Hashtable;
import java.util.Scanner;

/**
 *
 * @author root
 */
public class Que3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataTable table = null;

        try {
            System.out.print("Enter rows: ");
            int r = sc.nextInt();
            System.out.print("Enter columns: ");
            int c = sc.nextInt();

            table = new DataTable(r, c);

            while (true) {
                System.out.println("\n1.Insert Value");
                System.out.println("2.Display Table");
                System.out.println("3.Insert Row");
                System.out.println("4.Insert Column");
                System.out.println("5.Set Font");
                System.out.println("6.Set Foreground");
                System.out.println("7.Populate using Hashtable");
                System.out.println("0.Exit");

                System.out.print("Choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("Row: ");
                        int row = sc.nextInt();
                        System.out.print("Column: ");
                        int col = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Value: ");
                        String val = sc.nextLine();
                        table.setValue(row, col, val);
                        break;

                    case 2:
                        table.displayTable();
                        break;

                    case 3:
                        table.insertRow();
                        System.out.println("Row inserted");
                        break;

                    case 4:
                        table.insertColumn();
                        System.out.println("Column inserted");
                        break;

                    case 5:
                        sc.nextLine();
                        System.out.print("Font: ");
                        table.setFont(sc.nextLine());
                        break;

                    case 6:
                        sc.nextLine();
                        System.out.print("Foreground color: ");
                        table.setForeground(sc.nextLine());
                        break;

                    case 7:
                        Hashtable<Integer, String> ht = new Hashtable<>();
                        ht.put(1, "Data1");
                        ht.put(2, "Data2");
                        ht.put(3, "Data3");
                        table.populate(ht);
                        System.out.println("Table populated");
                        break;

                    case 0:
                        System.exit(0);
                }
            }

        } catch (TableException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
