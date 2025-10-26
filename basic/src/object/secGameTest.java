package object;

public class secGameTest {
    public static void main(String[] args) {
        secGame game1 = new secGame();
        //对第一个赋值
        game1.setRole("马超");
        game1.setSkillNumber(3);
        game1.setBasicHurt(900);

        //获取第一个的值
        System.out.println(game1.getRole());
        System.out.println(game1.getSkillNumber());
        System.out.println(game1.getBasicHurt());
    }
}
