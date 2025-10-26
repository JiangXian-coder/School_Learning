package stringPractice;

public class learning04 {
    public static void main(String[] args) {
        String str1 =new String("Hello World");
        String newStr =  reverse(str1);
        System.out.println(newStr);
    }

    public static String reverse(String str) {
        String reStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            reStr = reStr + c;
        }
        return reStr;
    }
}
