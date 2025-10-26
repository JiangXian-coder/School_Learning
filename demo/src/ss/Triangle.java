package ss;

public class Triangle extends shape{
    private double base;
    private double height;

    public Triangle(String name, double base, double height) {
        super(name);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("类型：三角形，底：" + base + "，高：" + height + "，面积：" + calculateArea());
    }
}
