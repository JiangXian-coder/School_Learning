package ss;

public abstract class shape {

    protected String name;

    public shape(String name) {
        this.name = name;
    }


    // 构造函数

    // 抽象方法：计算面积
    public abstract double calculateArea();

    // 显示图形信息方法
    public void displayInfo() {
        System.out.println("图形名称：" + name);
    }

}
