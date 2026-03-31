/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que1;

/**
 *
 * @author root
 */
// Main.java
public class Que1 {

    public static void main(String[] args) {

        // 🔹 Upcasting (Parent reference → Child object)
        Shape s1 = new Rectangle("Blue", 10, 5);
        Shape s2 = new Triangle("Red", 8, 6);

        // 🔹 Polymorphism
        System.out.println(s1);
        System.out.println(s2);

        // 🔹 Downcasting (Parent reference → Child reference)
        if (s1 instanceof Rectangle) {
            Rectangle r = (Rectangle) s1;
            System.out.println("Rectangle Area (Downcasting): " + r.getArea());
        }

        if (s2 instanceof Triangle) {
            Triangle t = (Triangle) s2;
            System.out.println("Triangle Area (Downcasting): " + t.getArea());
        }
    }
}
