package com.chen.interface01;

public class Dog extends Animal implements swim{
    public Dog(String name, String color) {
        super(name, color);
    }

    public Dog() {
    }
    public void eat()
    {
        System.out.println("狗吃骨头");
    }
    public void swim()
    {
        System.out.println("狗会游泳");
    }
}
