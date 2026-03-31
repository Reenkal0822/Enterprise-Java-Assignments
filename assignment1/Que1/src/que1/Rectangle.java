/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que1;

/**
 *
 * @author root
 */
// Rectangle.java
public class Rectangle extends Shape {

    private final int length;
    private final int width;

    public Rectangle(String color, int length, int width) {
        super(color); // Call Shape constructor
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle [Color=" + color +
               ", Length=" + length +
               ", Width=" + width +
               ", Area=" + getArea() + "]";
    }
}

