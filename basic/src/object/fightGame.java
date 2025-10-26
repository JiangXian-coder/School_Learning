package object;

import java.util.Random;

public class fightGame {
    private String name;
    private int blood;

    //无参构造
    public fightGame() {

    }

    //有参构造
    public fightGame(String name, int blood) {
        this.name = name;
        this.blood = blood;
    }

    //申明get和set方法
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public int getBlood() {
        return blood;
    }

    //攻击其他角色
    public void attack(fightGame role) {
        //攻击力的多少
        int attackPower;
        Random rand = new Random();
        attackPower = rand.nextInt(10) + 1;
        //剩余血量并修改
        int remainder = role.blood - attackPower;
        remainder = remainder < 0 ? 0 : remainder;
        role.setBlood(remainder);
        System.out.println(this.getName() + "出了拳头，对" + role.getName() + "造成了" +
                attackPower + "点伤害，" + role.getName() + "还剩" + remainder + "点血量");
    }

}
