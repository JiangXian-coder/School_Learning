package second;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class instant {
    public static void main(String[] args) {

//        instant时间戳

//        获取当前的时间（不带时区）
        Instant now = Instant.now();
        System.out.println(now);

//        指定时区的时间
        ZonedDateTime zonedDateTime = Instant.now().atZone(ZoneId.systemDefault());
        System.out.println(zonedDateTime);

//        根据指定的秒，毫秒来获取instant对象
        Instant instant = Instant.ofEpochMilli(3L);
        System.out.println(instant);
        Instant instant2 = Instant.ofEpochSecond(4L);
        System.out.println(instant2);

//        判断两个时间值的大小,即两个时间在时间轴上的先后顺序
        Instant instant3 = Instant.ofEpochSecond(5L);
        Instant instant4 = Instant.ofEpochSecond(1000L);
        boolean before = instant3.isBefore(instant4);
        boolean after = instant3.isAfter(instant4);
        System.out.println(before);
        System.out.println(after);

//        减少时间值
        Instant instant5 = Instant.ofEpochSecond(138791L);
        System.out.println(instant5);
        Instant instanted = instant5.minusSeconds(138790L);
        System.out.println(instanted);

//        增加时间值
        Instant instant6 = Instant.ofEpochSecond(1L);
        System.out.println(instant6);
        Instant instant1ed = instant6.plusSeconds(187328L);
        System.out.println(instant1ed);

//        获取时间对象,并解析和格式化时间
//        第一步:获取时间对象
        ZonedDateTime zonedDateTime1 = Instant.now().atZone(ZoneId.systemDefault());
        System.out.println(zonedDateTime1);
//        第二步:获取格式对象
        DateTimeFormatter dateStr = DateTimeFormatter.ofPattern("yyyy年MM月dd号 HH时mm分ss秒 EE a");
//        第三步:格式化
        String format = dateStr.format(zonedDateTime1);
        System.out.println(format);
    }
}
