package com.chen.interface01;

public class Rabbit extends Animal{
    public void eat(){
        System.out.println("兔子吃胡萝卜");
    }

    public Rabbit(String name, String color) {
        super(name, color);
    }

    public Rabbit() {
    }
}
