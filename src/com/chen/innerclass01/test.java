package com.chen.innerclass01;

public class test {
    public static void main(String[] args) {
        Swim s=new Swim(){
            @Override
            public void swim() {
                System.out.println("匿名内部类");
            }
        };
        goswimming( s);
    }
    public static void goswimming(Swim s){
        s.swim();
    }

}
