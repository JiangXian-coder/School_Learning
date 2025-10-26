package first;

import java.io.IOException;

public class runtime {
    public static void main(String[] args) throws IOException {
        Runtime runtime = Runtime.getRuntime();
//        Runtime.getRuntime().exec("shutdown -s -t 3600");
//        Runtime.getRuntime().exec("shutdown -a");
        //获取JVM能得到的内存大小，单位：M
        long MaxMemory = runtime.maxMemory()/1024/1024;
        System.out.println("虚拟机能获取的内存大小："+MaxMemory+"M"+" 合计："+((double)MaxMemory/1024)+"G");
        //JVM已经获取的内存大小，单位：M
        long Total = runtime.totalMemory()/1024/1024;
        System.out.println("虚拟机已经获取的内存大小："+Total+"M"+"合计："+((double)Total/1024)+"G");
        //JVM空闲的内存大小，单位：M
        long free = runtime.freeMemory()/1024/1024;
        System.out.println("虚拟机剩余的内存大小："+free+"M"+"合计"+((double)free/1024)+"G");
        int cpus = runtime.availableProcessors();
        System.out.println("cpu的线程数："+cpus);
    }
}
