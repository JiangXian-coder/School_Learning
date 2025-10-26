package ss;

public class Rectangle extends shape{
    private double length;
    private double width;

    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("类型：矩形，长：" + length + "，宽：" + width + "，面积：" + calculateArea());
    }


}
