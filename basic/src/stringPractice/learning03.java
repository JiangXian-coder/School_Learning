package stringPractice;

public class learning03 {
    public static void main(String[] args) {
        char[] arr = {'w', 'y', 'h'};
        String str1 = arrToString(arr);
        System.out.println(str1);
    }

    public static String arrToString(char[] arr) {
        if (arr == null) {
            return "";
        }
        if (arr.length == 0) {
            return "error";
        }
        String str = "";
        for (int i = 0; i < arr.length; i++) {
            str = str + arr[i];
        }
        return str;
    }
}
