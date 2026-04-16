package com.chen.interface02;

public class PingpangAthlete extends Person implements Study,SayEnglish{
    @Override
    public void say() {
        System.out.println("乒乓球运动员说英语");
    }

    @Override
    public void study() {
        System.out.println("乒乓球运动员学习打乒乓球");
    }
    public PingpangAthlete(String name, int age) {
        super(name, age);
    }
    public PingpangAthlete() {
    }
}
