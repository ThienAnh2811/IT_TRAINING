package org.example.Bai1;


class Shape {
    public double width;
    public double height;

    public Shape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void displayInfo() {
        System.out.println("Shape Info -> Width: " + width + ", Height: " + height);
    }
}
