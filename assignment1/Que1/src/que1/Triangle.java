/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que1;

/**
 *
 * @author root
 */
// Triangle.java
public class Triangle extends Shape {

    private final int base;
    private final int height;

    public Triangle(String color, int base, int height) {
        super(color); 
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle [Color=" + color +
               ", Base=" + base +
               ", Height=" + height +
               ", Area=" + getArea() + "]";
    }
}

