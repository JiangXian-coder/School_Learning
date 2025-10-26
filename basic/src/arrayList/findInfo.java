package arrayList;

import java.util.ArrayList;

public class findInfo {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<User>();

        User u1=new User("计算机001","马云","pqwofjas");
        User u2=new User("计算机002","雷军","aicnaisd");
        User u3=new User("计算机003","金凡","sfcafvas");

        users.add(u1);
        users.add(u2);
        users.add(u3);

        System.out.println(checkUser(users,"计算机003"));

    }

    public static boolean checkUser(ArrayList<User> users,String id){
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            String getId = u.getId();
            if(getId.equals(id)){
                return true;
            }
        }
        return false;
    }
}
