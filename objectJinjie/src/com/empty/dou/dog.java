package com.empty.dou;

public class dog extends Animal{

    public dog() {
    }

    public dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("dog eating dog");
    }
}
