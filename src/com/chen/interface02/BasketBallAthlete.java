package com.chen.interface02;

public class BasketBallAthlete extends Person implements Study{
    @Override
    public void study() {
        System.out.println("篮球运动员学习篮球");
    }
    public BasketBallAthlete(String name, int age) {
        super(name, age);
    }
    public BasketBallAthlete() {
    }
}
