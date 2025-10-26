package object;

public class thGame {
    private int score;
    private String role;

    //构造无参方法
    public thGame() {
    }

    //构造有参方法


    public thGame(int score, String role) {
        this.score = score;
        this.role = role;
    }

    //get和set

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
