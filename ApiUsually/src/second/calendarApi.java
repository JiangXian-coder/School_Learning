package second;

import java.util.Calendar;
import java.util.Date;

public class calendarApi {
    public static void main(String[] args) {
//        Calendar表示一个时间的日历对象，不能new，需要get
        Calendar calendar = Calendar.getInstance();
//        getTime获取时间对象
        Date date = calendar.getTime();
//        用calendar调用成员属性来获取对应的值
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_YEAR);
        int week = calendar.get(Calendar.DAY_OF_WEEK);
        System.out.println(year);
        System.out.println(getMonth(month));
        System.out.println(day);
        System.out.println(getWeek(week));
        System.out.println(date);
    }

//    查表法:通过索引和数组产生联系直接返回
    private static String getWeek(int weekDay) {
        String[] weekDayResult = {"","星期天","星期一","星期二",
                "星期三","星期四","星期五","星期六"};
        return weekDayResult[weekDay];
    }

    public static String getMonth(int m) {
        String[] monthArr = {"一月","二月","三月","四月","五月","六月",
                "七月","八月","九月","十月","十一月","十二月"};
        return monthArr[m];
    }
}
