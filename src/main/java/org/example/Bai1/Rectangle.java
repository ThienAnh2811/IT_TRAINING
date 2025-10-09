package org.example.Bai1;


import org.example.Bai1.Shape;

class Rectangle extends Shape {

    public Rectangle(double width, double height) {
        super(width, height);
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void displayInfo() {
        System.out.println("Rectangle:");
        System.out.println(" Width: " + width);
        System.out.println(" Height: " + height);
        System.out.println(" Area: " + getArea());
        System.out.println(" Perimeter: " + getPerimeter());
    }
}
