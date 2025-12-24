
package model;


public class Rectangle extends Shape {
    
    private double width, length;

    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }
    
    
    
    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return (length + width)*2;
    }

    @Override
    public void printResult() {
        System.out.println("--- Rectangle ---");
        System.out.println("Width: "+ width);
        System.out.println("Length: "+ length);
        System.out.println("Area: "+ getArea());
        System.out.println("Perimeter: "+ getPerimeter());
    }
    
}
