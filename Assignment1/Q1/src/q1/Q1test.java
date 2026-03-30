/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */
public class Q1test {
    public static void main(String[] args) {
        
        Shape shape1 = new Rectangle("Red", 10, 5);
        Shape shape2 = new Triangle("Blue", 8, 6);

        
        System.out.println(shape1);
        if (shape1 instanceof Rectangle) {
            Rectangle rect = (Rectangle) shape1; // Downcasting
            rect.rectangleInfo();
        }

        System.out.println("-------------------------");

        
        System.out.println(shape2);
        if (shape2 instanceof Triangle) {
            Triangle tri = (Triangle) shape2; // Downcasting
            tri.triangleInfo();
        }
    }
}