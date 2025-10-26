package com.skadj.aij;

public class Test {
    public static void main(String[] args) {
        frog f = new frog("小青蛙",13);
        f.swimming();
        f.eat();

        dog d = new dog("小狗",1);
        d.swimming();
        d.eat();

        cat c = new cat("小猫",12);
        c.eat();

        System.out.println();
    }
}
