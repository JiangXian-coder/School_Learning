package arrayList;

public class role {
    private String name;
    private int level;
//    无参
    public role(){

    }
//    有参
    public role(String name,int level){
        this.name = name;
        this.level = level;
    }
//    set和get方法
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setLevel(int level){
        this.level = level;
    }
    public int getLevel(){
        return level;
    }

}
