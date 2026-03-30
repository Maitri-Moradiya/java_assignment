/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q1;


abstract class Shape { 
    
    protected String color;
    
    public Shape(String color) 
    { this.color = color; }
    
    public abstract double getArea();
    @Override
    public String toString() { return "Color: " + color; }
}

class Rectangle extends Shape {
    
    private int length, width;
    
    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double getArea() { return length * width; }
    
    @Override
    public String toString() {
        return super.toString() + ", Rectangle [Area=" + getArea() + "]";
    }
    
    public void rectangleInfo() { System.out.println("This is a Rectangle"); }
}

class Triangle extends Shape {
    private int base, height;
    
    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    @Override
    public double getArea() { return 0.5 * base * height; }
    @Override
    
    public String toString() {
        return super.toString() + ", Triangle [Area=" + getArea() + "]";
    }
    
    public void triangleInfo() { System.out.println("This is a Triangle"); }
}