/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que1;

/**
 *
 * @author root
 */
// Shape.java
public abstract class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Abstract method (must be implemented by subclasses)
    public abstract double getArea();

    @Override
    public String toString() {
        return "Shape color: " + color;
    }
}
