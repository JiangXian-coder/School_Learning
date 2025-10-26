package object;

public class gameSkin {
    private String name;
    private float price;
    private int bank;

    //无参
    public gameSkin() {

    }

    //有参
    public gameSkin(String name, float price, int bank) {
        this.name = name;
        this.price = price;
        this.bank = bank;
    }

    //Get  Set方法
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getPrice() {
        return price;
    }

    public void setBank(int bank) {
        this.bank = bank;
    }

    public int getBank() {
        return bank;
    }


}
