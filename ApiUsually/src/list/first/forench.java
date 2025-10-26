package list.first;

import java.util.ArrayList;
import java.util.function.Consumer;

public class forench {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        //增强for遍历
        for(String str : list){
            System.out.println(str);
        }
//        lambda表达式结合foreach进行遍历
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        //
        list.forEach(s-> System.out.println(s));
    }
}
