package second;

public class parseIntHomeWork {
    public static void main(String[] args) {
        String str = "1234325";
//        过滤异常数据
        String regex = "[1-9]\\d{1,7}";
        if (str.matches(regex)) {
            int number = getNumber(str);
            System.out.println(number);
        }
        else
        {
            System.out.println("数据不太对哦");
        }
    }

    private static int getNumber(String str) {
        int number = 0;
//        获取每个字符
        for (int i = 0; i < str.length(); i++) {
            Character c = str.charAt(i);
            int temp = c - '0';
            number = number * 10 + temp;
        }
        return number;
    }
}
