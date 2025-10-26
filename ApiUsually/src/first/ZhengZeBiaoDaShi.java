package first;

public class ZhengZeBiaoDaShi {
    public static void main(String[] args) {

        String tel = "13128469307";
        String tel2 = "03128469307";
        String tel3 = "13138469307";

//        System.out.println(tel.matches("[1][3-9]\\d{9}"));
//        System.out.println(tel2.matches("[1][3-9]\\d{9}"));
//        System.out.println(tel3.matches("[1][3-9]\\d{9}"));

        String QQ_email = "3413423567@qq.com";
        String QQ_email2 = "3413423567@qq.com";
        String QQ_email3 = "3413423567@qq.com";

        System.out.println(QQ_email.matches("[1-9]\\d{5,9}@qq.com"));

    }
}
