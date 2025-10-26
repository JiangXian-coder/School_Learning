package second;

import java.util.Date;

public class dateApi {
    public static void main(String[] args) {
//        第一步：新建date对象
        Date date = new Date();
        System.out.println(date);
//        第二步：调用方法
        long time = date.getTime();
        System.out.println(time/1000/60/60/24/365);
        date.setTime(time+1000L*60*60*24);
        System.out.println(date);
    }
}
