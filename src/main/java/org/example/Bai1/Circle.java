package org.example.Bai1;


import org.example.Bai1.Shape;

class Circle extends Shape {

    public Circle(double radius) {
        super(radius, radius);
    }

    public double getArea() {
        return Math.PI * width * width;
    }

    public double getCircumference() {
        return 2 * Math.PI * width;
    }

    @Override
    public void displayInfo() {
        System.out.println("Circle:");
        System.out.println(" Radius: " + width);
        System.out.println(" Area: " + String.format("%.2f", getArea()));
        System.out.println(" Circumference: " + String.format("%.2f", getCircumference()));
    }
}
