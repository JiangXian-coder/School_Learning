package arrayList;

import java.util.ArrayList;

public class test1 {
    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();

        Phone p1 = new Phone("小米",1999);
        Phone p2 = new Phone("苹果",8000);
        Phone p3 = new Phone("锤子",2999);

        phones.add(p1);
        phones.add(p2);
        phones.add(p3);

        ArrayList<Phone> resultPhones = getPhoneInfo(phones);
        for (int i = 0; i < resultPhones.size(); i++) {
            Phone phone = resultPhones.get(i);
            System.out.println(phone.getBrand()+"---"+phone.getPrice());
        }

    }
    public static ArrayList<Phone> getPhoneInfo(ArrayList<Phone> phones)
    {
        ArrayList<Phone> resultPhones = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone p = phones.get(i);
            float price = p.getPrice();
            if(price < 3000)
            {
                resultPhones.add(p);
            }
        }
        return resultPhones;

    }
}
