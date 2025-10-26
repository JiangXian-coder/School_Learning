package second;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Set;

public class jdk8time {
    public static void main(String[] args) {
        //jdk8以后新的时间类简化了代码，Zoneid表示时区
        Set<String> set = ZoneId.getAvailableZoneIds();
        System.out.println(set);
//        系统默认时区
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println(zoneId);

//        指定一个时区
        ZoneId zoneId2 = ZoneId.of("Europe/Berlin");
        System.out.println(zoneId2);
    }
}
