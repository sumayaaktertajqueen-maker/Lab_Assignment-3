/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.birddemo;

/**
 *
 * @author LENOVO
 */
abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}

class Eagle extends Bird {
    @Override
    void fly() {
        System.out.println("Eagle: Flying high in the sky.");
    }

    @Override
    void makeSound() {
        System.out.println("Eagle: Screech! Screech!");
    }
}

class Hawk extends Bird {
    @Override
    void fly() {
        System.out.println("Hawk: Soaring through the air.");
    }

    @Override
    void makeSound() {
        System.out.println("Hawk: Caw! Caw!");
    }
}

public class BirdDemo {
    public static void main(String[] args) {
        Bird eagle = new Eagle();
        Bird hawk = new Hawk();

        eagle.fly();
        eagle.makeSound();

        hawk.fly();
        hawk.makeSound();
    }
}

