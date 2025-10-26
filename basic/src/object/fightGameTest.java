package object;

public class fightGameTest {
    public static void main(String[] args) {
        fightGame role1 = new fightGame("李信", 100);
        fightGame role2 = new fightGame("马超", 100);

        //开始战斗
        while (true) {
            role1.attack(role2);
            if(role2.getBlood()==0)
            {
                System.out.println("恭喜"+ role1.getName()+"击败了"+role2.getName());
                break;
            }
            role2.attack(role1);
            if(role1.getBlood()==0)
            {
                System.out.println("恭喜"+ role2.getName()+"击败了"+role1.getName());
                break;
            }
        }
    }
}
