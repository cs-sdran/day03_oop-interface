package com.chen.interface01;

public class test01 {
    public static void main(String[] args) {
        Dog dog = new Dog("小黑狗","Black");
        System.out.println(dog.getName()+":"+dog.getColor());
        dog.eat();
        dog.swim();

        Frog frog = new Frog("小青蛙", "Green");
        System.out.println(frog.getName()+":"+frog.getColor());
        frog.eat();
        frog.swim();

    }
}
