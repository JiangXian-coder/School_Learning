package object;

public class secGame {
    //属性(成员变量)
    private String role;
    private int skillNumber;
    private float basicHurt;

    //行为(方法)
    //赋值
    public void setRole(String role) {
        this.role = role;
    }

    //向外传递
    public String getRole() {
        return role;
    }

    public void setSkillNumber(int num) {
        if (num >= 0 && num <= 4) {
            skillNumber = num;
        } else {
            System.out.println("非法数据");
        }
    }

    public int getSkillNumber() {
        return skillNumber;
    }

    public void setBasicHurt(float basicHurt) {
        if (basicHurt >= 150 && basicHurt <= 400) {
            this.basicHurt = basicHurt;
        } else {
            System.out.println("超标");
        }
    }

    public float getBasicHurt() {
        return basicHurt;
    }
}
