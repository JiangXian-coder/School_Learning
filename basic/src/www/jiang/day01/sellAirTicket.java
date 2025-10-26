package www.jiang.day01;

import java.util.Scanner;

public class sellAirTicket {
    public static void main(String[] args) {

        //输入票原价，月份，舱位，旺季淡季折扣
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入票的原价:");
        int ticket = sc.nextInt();
        System.out.println("请输入月份:");
        int month = sc.nextInt();
        System.out.println("请输入舱位(0 头等舱 1 经济舱):");
        int seat = sc.nextInt();
        double _1price0 = 0.9;
        double _1price1 = 0.85;
        double _0price0 = 0.7;
        double _0price1 = 0.65;
        int result = 0;
        //判断月份是淡季还是旺季
        if (month >= 5 && month <= 10) {
            //旺季，再判断舱位
            result = getTicket(ticket, seat, _1price1, _1price0);
        } else if ((month >= 1 && month <= 4) || (month >= 11 && month <= 12)) {
            //淡季，再判断舱位
            result = getTicket(ticket, seat, _0price1, _0price0);
        }
        System.out.println(result);

    }

    public static int getTicket(int in_ticket, int in_seat, double price1, double price0) {
        int out_ticket = 0;
        if (in_seat == 1) {
            out_ticket = (int) (in_ticket * price1);
        } else if (in_seat == 0) {
            out_ticket = (int) (in_ticket * price0);
        }
        return out_ticket;
    }
}
