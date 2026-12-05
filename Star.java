import mayflower.*;

public class Star extends Actor {
    public Star() {
        MayflowerImage img = new MayflowerImage("img/animations/double-score.png");
        img.scale(40, 40);
        setImage(img);
    }
    public void act() {}
}