package first;

import java.util.Scanner;

public class JavaTask {
    public static void main(String[] args) {

        //定义华为手机的信息
        int huaweiNum;
        double huaweiTotalPrice;
        //定义小米手机的信息
        int xiaomiNum;
        double xiaomiTotalPrice;


//        键盘录入信息
        Scanner sc = new Scanner(System.in);

        System.out.println("品牌型号：华为");
        System.out.println("尺寸：5.5");
        System.out.println("价格：3688.88");
        System.out.println("配置：8+128g 全面刘海屏");
        System.out.println("请输入华为手机的库存:");
        huaweiNum = sc.nextInt();
        huaweiTotalPrice = huaweiNum * 3688.88;
        System.out.println("库存华为手机的总金额：" + huaweiTotalPrice);

        System.out.println("品牌型号：小米");
        System.out.println("尺寸：5.0");
        System.out.println("价格:2988.88");
        System.out.println("配置：4+64g 全面屏");
        System.out.println("请输入小米手机的库存:");
        xiaomiNum = sc.nextInt();
        xiaomiTotalPrice = xiaomiNum * 2988.88;

        //打印最终清单
        System.out.println("-----------库存清单-----------");
        System.out.println("-----------库存清单-----------");
        System.out.println("品牌型号\t\t尺寸\t价格\t配置\t\t\t\t库存数量\t\t总价");
        System.out.println("华为\t\t5.5\t\t3688.88\t8+128g 全面刘海屏\t"+huaweiNum+"\t\t\t"+huaweiTotalPrice);
        System.out.println("小米\t\t5.0\t\t2988.88\t4+64g 全面屏\t\t\t"+xiaomiNum+"\t\t\t"+xiaomiTotalPrice);
        System.out.println("-----------------------------");
        System.out.println("总库存:"+(huaweiNum+xiaomiNum));
        System.out.println("库存总价:"+(huaweiTotalPrice+xiaomiTotalPrice));

    }
}
