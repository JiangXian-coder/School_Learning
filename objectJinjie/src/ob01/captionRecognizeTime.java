package ob01;

import java.util.Scanner;

public class captionRecognizeTime {
    public static void main(String[] args) {
        double time_k = 18.6 / 29.3;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你要识别字幕视频的总时长（单位：秒）：");
        double totalTime = sc.nextDouble();

        double time=totalTime*time_k;
        int minutes = (int)time/60;
        System.out.println("所需时间为："+time+"秒"+"\t"+"合计"+minutes+"分钟");
    }
}
