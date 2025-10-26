package arrayList;


import java.util.ArrayList;

public class learning02 {
    public static void main(String[] args) {
        ArrayList<role> roles = new ArrayList<>();

        role r1 = new role("马超",14);
        role r2 = new role("关羽",15);
        roles.add(r1);
        roles.add(r2);
        for (int i = 0; i < roles.size(); i++) {
            role temp = roles.get(i);
            System.out.println(temp.getName()+"---"+temp.getLevel());
        }
    }
}
