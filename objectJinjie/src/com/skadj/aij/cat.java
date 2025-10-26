package com.skadj.aij;

public class cat extends Animal {

    public cat() {
    }

    public cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("cat eat");
    }
}
