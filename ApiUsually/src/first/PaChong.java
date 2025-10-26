package first;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PaChong {
    public static void main(String[] args) {
//        需求：把下面文本中的电话，邮箱，手机号，热线都爬取出来。
//        来黑马程序员学习Java，
//        电话:18512516758，18512508907
//        或者联系邮箱：boniu@itcast.cn,
//        座机电话：01036517895,010-98951256
//        邮箱：bozai@itcast.cn,
//        热线电话：400-618-9090，400-618-4000,4006184000,4006189090
        String needString="来黑马程序员学习Java，\n" +
                "isfnwHello3\n" +
                "或者联系邮箱：boniu@itcast.cn,\n" +
                "Hello2\n" +
                "邮箱：bozai@itcast.cn,\n" +
                "热线电话：400-6Hello918-9090，400-618-4000,4006184000,4006189090";
        String regex="Hello[0-9]";
                //获取正则表达式的对象
        Pattern pt = Pattern.compile(regex);
        //获取文本匹配器的对象
        Matcher m = pt.matcher(needString);

        while(m.find()){
            String target = m.group();
            System.out.println(target);
        }
    }
}
