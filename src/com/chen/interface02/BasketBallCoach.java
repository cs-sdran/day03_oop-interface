package com.chen.interface02;

public class BasketBallCoach extends Person implements Teach{
    @Override
    public void teach() {
        System.out.println("篮球教练教篮球");
    }

    public BasketBallCoach(String name, int age) {
        super(name, age);
    }

    public BasketBallCoach() {
    }
}
