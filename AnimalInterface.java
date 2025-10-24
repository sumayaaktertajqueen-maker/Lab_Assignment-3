/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.animalinterface;

/**
 *
 * @author LENOVO
 */
interface Animal {
    void bark();
}

class Dog implements Animal {
    @Override
    public void bark() {
        System.out.println("Dog is barking!");
    }
}

public class AnimalInterface {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.bark();
    }
}

