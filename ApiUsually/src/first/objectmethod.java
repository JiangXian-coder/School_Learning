package first;

public class objectmethod {
    public static void main(String[] args) {
        //返回对象的值
        Student s1 = new Student("张三",12);
        Student s2 = new Student("三",12);
        System.out.println(s1.equals(s2));
    }
}
