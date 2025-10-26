package first;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class dateapi {
    public static void main(String[] args) {
        String str1 = "a1b2c3d";
        String regex="\\d";
        String regex2="";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(str1);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
