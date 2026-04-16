package com.chen.interface01;

public class Frog extends Animal implements swim{
    public Frog(String name, String color) {
        super(name, color);
    }

    public Frog() {
    }

    @Override
    public void eat() {
        System.out.println("青蛙吃虫子");

    }
    public void swim() {
        System.out.println("青蛙可以游");
    }
}
