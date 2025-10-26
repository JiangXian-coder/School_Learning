package object;

public class GameTest {
    public static void main(String[] args) {
        Game game1 = new Game();
        Game game2 = new Game();

        //给成员赋值
        game1.role = "鲁班七号";
        System.out.println(game1.role);
        game1.skillNumber = 3;
        System.out.println(game1.skillNumber);
        game1.basicHurt = 200;
        System.out.println(game1.basicHurt);


        //调用成员的行为
        game1.duiXian();
        game1.zhiYuan();

        game2.role = "大乔";
        System.out.println(game2.role);
        game2.skillNumber = 4;
        System.out.println(game2.skillNumber);
        game2.basicHurt = 400;
        System.out.println(game2.basicHurt);

        game2.zhiYuan();
    }
}
