/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.animalproject;

/**
 *
 * @author LENOVO
 */
abstract class Animal {
    abstract void eat();
    abstract void sleep();
}

class Lion extends Animal {
    @Override
    void eat() {
        System.out.println("Lion eats meat.");
    }

    @Override
    void sleep() {
        System.out.println("Lion sleeps on grassland.");
    }
}

class Tiger extends Animal {
    @Override
    void eat() {
        System.out.println("Tiger eats meat and occasionally hunts in water.");
    }

    @Override
    void sleep() {
        System.out.println("Tiger sleeps in a hidden spot.");
    }
}

class Deer extends Animal {
    @Override
    void eat() {
        System.out.println("Deer grazes on grass and leaves.");
    }

    @Override
    void sleep() {
        System.out.println("Deer sleeps in open fields.");
    }
}

public class AnimalProject {
    public static void main(String[] args) {
        Animal lion = new Lion();
        Animal tiger = new Tiger();
        Animal deer = new Deer();

        lion.eat();
        lion.sleep();

        System.out.println();

        tiger.eat();
        tiger.sleep();

        System.out.println();

        deer.eat();
        deer.sleep();
    }
}

