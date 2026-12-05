import mayflower.*;

public class MyMayflower extends Mayflower {
    private Runner runner;
    public MyMayflower() {
        super("Subway Runner", 344, 600);
    }

    public void init() {
        Mayflower.setWorld(new TitleWorld());
    }

    public static void main(String[] args) {
        new MyMayflower();
    }
}