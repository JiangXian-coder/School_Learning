package list.first;

import java.util.ArrayList;

public class collection {
    public static void main(String[] args) {
        ArrayList<Student> students= new ArrayList<>();

        Student s1 = new Student("张三",12);
        Student s2 = new Student("李四",12);
        Student s3 = new Student("王五", 34);

//        给集合添加对象
        students.add(s1);
        students.add(s2);
        students.add(s3);

//        判断集合里是否包含某一个对象
        System.out.println(students.contains(s3));

//        集合的长度
        int size = students.size();
        System.out.println(size);


//        删除集合里的某一个对象
        students.remove(s3);
        System.out.println(students.contains(s3));

        //        判断集合里的对象是否包含一样
        //如果姓名和年龄一样就认为集合里的对象已经有了我们要判断的那个对象
//      需要重写自定义对象类里的equal方法，因为在方法底层是调用object里的equal方法
//        而object里的equal方法是判断两个对象的地址值
        Student s4 = new Student("张三",12);
        System.out.println(students.contains(s4));

//        清空对象
        students.clear();
        System.out.println(students.contains(s1));

//        判断集合是否为空
        System.out.println(students.isEmpty());

    }
}
