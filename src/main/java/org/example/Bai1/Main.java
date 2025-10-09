package org.example.Bai1;

public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape(10, 20);
        Rectangle rectangle = new Rectangle(5, 10);
        Circle circle = new Circle(7);

        System.out.println("Shape Information");
        shape.displayInfo();
        System.out.println();

        rectangle.displayInfo();
        circle.displayInfo();
    }
}