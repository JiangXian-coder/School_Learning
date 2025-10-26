package com.skadj.aij;

public class dog extends Animal implements swim{
    public dog(String name, int age) {
        super(name, age);
    }

    public dog() {
    }

    @Override
    public void eat() {
        System.out.println("dog eat");
    }

    @Override
    public void swimming() {
        System.out.println("dog swimming");
    }
}
