package second;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class simpledateformat {
    public static void main(String[] args) throws ParseException {
//        使用simpledateformat时需要simpledateformat对象和date=对象
//        simpledateformat可以自定义获取时间值的格式

//        第一步
        Date date = new Date();
        System.out.println(date);
//        第二步
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒");
//        第三步
        String format = sdf.format(date);
        System.out.println(format);

//        用字符串倒推出date对象
        String date2 = "2003/03/23";
//        第一步：先定义simpledateformat对象，这个对象的自定义要和字符串的时间格式一样
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy/MM/dd");
//        第二步:用parse方法来获取date对象
        Date date1 = sdf2.parse(date2);
//        第三步：把上面获取到的对象看成自定义格式所使用的对象，
//        此时要新建simpledateformat对象来自定义时间格式
        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy年MM月dd日");
        String format1 = sdf3.format(date1);
        System.out.println(format1);

    }
}
