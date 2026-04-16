package com.chen.interface02;

public class PingpangCoach extends Person implements Teach,SayEnglish{
    @Override
    public void say() {
        System.out.println("乒乓球教练说英语");
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练教打乒乓球");
    }
    public PingpangCoach(String name, int age) {
        super(name, age);
    }
    public PingpangCoach() {
    }
}
