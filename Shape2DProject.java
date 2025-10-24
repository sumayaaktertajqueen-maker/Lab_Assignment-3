/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shape2dproject;

/**
 *
 * @author LENOVO
 */
abstract class Shape2D {
    abstract void draw();
    abstract void resize();
}

class Rectangle extends Shape2D {
    @Override
    void draw() {
        System.out.println("Rectangle: Drawing a rectangle.");
    }

    @Override
    void resize() {
        System.out.println("Rectangle: Resizing the rectangle.");
    }
}

class Circle extends Shape2D {
    @Override
    void draw() {
        System.out.println("Circle: Drawing a circle.");
    }

    @Override
    void resize() {
        System.out.println("Circle: Resizing the circle.");
    }
}

public class Shape2DProject {
    public static void main(String[] args) {
        Shape2D rectangle = new Rectangle();
        Shape2D circle = new Circle();

        rectangle.draw();
        rectangle.resize();

        circle.draw();
        circle.resize();
    }
}

