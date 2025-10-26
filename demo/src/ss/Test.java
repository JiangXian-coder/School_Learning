package ss;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        //利用了面向对象的多态性，来统一求面积的方法。按需重写
        ArrayList<shape> shapes = new ArrayList<>();

        Circle circle = new Circle("圆",10);
        shapes.add(circle);
        shapes.add(new Rectangle("矩形",10,20));
        shapes.add(new Triangle("三角形",4,3));


        String maxAreaName=shapes.get(0).name;
        double maxArea=shapes.get(0).calculateArea();
        double totalArea=0;
        //遍历图形信息
        for (shape shape : shapes) {
            shape.displayInfo();
            totalArea = shape.calculateArea()+totalArea;
            if (shape.calculateArea()>maxArea)
            {
                maxArea = shape.calculateArea();
                maxAreaName = shape.name;
            }
        }
        //总面积
        System.out.println(totalArea);
        //最大图形
        System.out.println(maxAreaName);

    }

}
