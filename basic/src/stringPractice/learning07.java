package stringPractice;

import java.util.StringJoiner;

public class learning07 {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner(",","[","]");
        sj.add("acda").add("sacf").add("按此");
        String s=sj.toString();
        System.out.println(s);
    }
}
