package www.jiang.day01;

import java.util.Random;

public class learning05 {

    public static void main(String[] args) {
        int[] Score = getScore();
        int max = getMax(Score);
        int min = getMin(Score);
        for(int i = 0;i < Score.length;i++){
            System.out.println(Score[i]);
        }
        System.out.println("最高分为" + max);
        System.out.println("最低分为" + min);

        int average = getAverage(Score, max, min);
        System.out.println("平均分" + average);
    }
    //获取成绩数组
    public static int[] getScore(){
        int[] score = new int[6];
        Random r = new Random();
        for(int i = 0;i < score.length;i++){
            score[i] = r.nextInt(100)+1;
        }
        return score;
    }

    //找出最高分
    public static int getMax(int[] in_score){
        int max = in_score[0];
        for(int i = 1;i < in_score.length;i++){
            if(in_score[i] > max){
                max = in_score[i];
            }
        }
        return max;
    }
    //找出最低分
    public static int getMin(int[] in_score){
        int min = in_score[0];
        for(int i = 1; i < in_score.length;i++){
            if(in_score[i] < min)
            {
                min = in_score[i];
            }
        }
        return min;
    }
    //累加求和减分求平均分
    public static int getAverage(int[] in_score,int in_max,int in_min){
        int sum = 0;
        for(int i = 0;i < in_score.length;i++){
            sum = sum + in_score[i];
        }
        sum = sum - in_max - in_min;
        return sum/(in_score.length-2);
    }
}
