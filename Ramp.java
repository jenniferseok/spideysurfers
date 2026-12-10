import mayflower.MayflowerImage;

public class Ramp extends DownMvmtActor {
    public static final int LENGTH = 50;

    public Ramp() {
        MayflowerImage image = new MayflowerImage("img/ramp_up.png");
        image.scale(Train.WIDTH, LENGTH);
        setImage(image);
    }
}
