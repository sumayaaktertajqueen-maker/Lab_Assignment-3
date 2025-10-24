/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shapeproject;

/**
 *
 * @author LENOVO
 */
public class Shapeproject {

    abstract static class Shape {
        abstract double calculateArea();
        abstract double calculatePerimeter();
    }

    static class Circle extends Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double calculateArea() {
            return Math.PI * radius * radius;
        }

        @Override
        double calculatePerimeter() {
            return 2 * Math.PI * radius;
        }
    }

    static class Triangle extends Shape {
        double a, b, c;

        Triangle(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        double calculateArea() {
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        @Override
        double calculatePerimeter() {
            return a + b + c;
        }
    }

    public static void main(String[] args) {
        Circle circle = new Circle(4.0);
        System.out.println("Radius of the Circle: " + circle.radius);
        System.out.println("Area of the Circle: " + circle.calculateArea());
        System.out.println("Perimeter of the Circle: " + circle.calculatePerimeter());

        System.out.println();

        Triangle triangle = new Triangle(3.0, 4.0, 5.0);
        System.out.println("Sides of the Triangle are: " + triangle.a + ", " + triangle.b + ", " + triangle.c);
        System.out.println("Area of the Triangle: " + triangle.calculateArea());
        System.out.println("Perimeter of the Triangle: " + triangle.calculatePerimeter());
    }
}


