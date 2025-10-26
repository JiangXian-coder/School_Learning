package second;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class localtime {
    public static void main(String[] args) {
//        获取本地系统的时间
        LocalDate now = LocalDate.now();
//        指定时间
        LocalDate now2 = LocalDate.of(2010, 12, 23);
//        获取两个时间之间的间隔
        Period period = Period.between(now2, now);
//        调用对象方法来获取peroid对象里的各个值
        long totalMonths = period.toTotalMonths();
        System.out.println(totalMonths);
        System.out.println(period);
        System.out.println(now);
//        时间的比较
        System.out.println(now.isAfter(now2));

//        获取本地系统的时间，带时区，精确到秒
        LocalTime now3 = LocalTime.now();
        System.out.println(now3);
        LocalTime now4 = LocalTime.of(21, 22, 34, 124);
        System.out.println(now4);

//        LocalDateTime包括了localtime和localdate
        LocalDateTime lt1 = LocalDateTime.now();
        System.out.println(lt1);
        LocalDateTime lt2 = LocalDateTime.of(2010, 12, 23, 12, 34);
        Duration duration = Duration.between(lt2, lt1);
        System.out.println(duration.getSeconds());

//        ChronoUnit经常用于计算两个时间的间隔,
//        要计算哪个时间间隔直接调用对象的方法就行了,再betwwen
        LocalDateTime lt3 = LocalDateTime.now();
        LocalDateTime lt4 = LocalDateTime.of(2010, 12, 23, 12, 34);
        long chronn = ChronoUnit.YEARS.between(lt4, lt3);
        System.out.println(chronn);
    }
}
