package list.first;

import java.util.ArrayList;
import java.util.Iterator;

public class iterater {
    public static void main(String[] args) {
        ArrayList<Student> students= new ArrayList<>();

        Student s1 = new Student("张三",12);
        Student s2 = new Student("李四",12);
        Student s3 = new Student("王五", 34);

//        给集合添加对象
        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println(students.contains(s1));
        //创建迭代器的对象，迭代器对于遍历集合是通用的，默认指针指向第一个元素
        Iterator<Student> iterator = students.iterator();
//        利用循环便利集合
        //iterator.hasNext()判断当前指针指向的位置有没有元素
        while (iterator.hasNext()) {
            //iterator.next()做了两件事，获取元素，移动指针
            Student student = iterator.next();
            System.out.println(student.getName());
            if (student.getName().equals("张三")){
//                iterator.remove()消除当前的元素，利用迭代器进行消除，因为没有索引
                iterator.remove();
            }

        }
        System.out.println(students.contains(s1));
        System.out.println(students.size());
    }
}
