package com.skadj.aij;

public class frog extends Animal implements swim{
    public frog() {
    }

    public frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("frog eat");
    }

    @Override
    public void swimming() {
        System.out.println("frog swimming");
    }
}
