package ss;

public class Circle extends shape {
    private double radius;
    private final double PI = 3.14159;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("类型：圆形，半径：" + radius + "，面积：" + calculateArea());
    }
}
