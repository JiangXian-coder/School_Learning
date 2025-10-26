package arrayList;

import java.util.ArrayList;

public class learning01 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
//        增
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        System.out.println(list);
//        遍历
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
//        删(返回值boolean类型)
        Boolean deleted = list.remove("a");
        System.out.println(deleted);
        System.out.println(list);
        String deleted02 = list.remove(1);
        System.out.println(deleted02);
        System.out.println(list);
//        改
        String seted = list.set(1, "爱吃");
        System.out.println(seted);
        System.out.println(list);
//         查
        String geted = list.get(1);
        System.out.println(geted);
        System.out.println(list);

    }
}
