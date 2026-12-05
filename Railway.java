import mayflower.*;

public class Railway extends Actor {
    public Railway() {
        MayflowerImage img;
        img = new MayflowerImage("img/track_overlay.png");
        img.scale(64, 64);
        setImage(img);
    }
    public void act() {}
}