package object;

public class Game {
    //属性(成员变量)
    String role;
    int skillNumber;
    int basicHurt;

    //行为(方法)
    public void duiXian() {
        System.out.println("被击杀");
    }

    public void zhiYuan() {
        System.out.println("豪取5杀");
    }
}
