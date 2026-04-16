package com.chen.interface02;

public class test {
    public static void main(String[] args) {
        PingpangAthlete a = new PingpangAthlete("小王", 18);
        System.out.println(a.getName()+":"+a.getAge());
        a.say();
        a.study();

        PingpangCoach b = new PingpangCoach("小孙",38);
        System.out.println(b.getName()+":"+b.getAge());
        b.teach();
        b.say();

    }
}
