import mayflower.Actor;
import mayflower.MayflowerImage;

public class Ramp extends Actor {
    public static final int LENGTH = 50;

    public Ramp() {
        MayflowerImage image = new MayflowerImage("img/ramp_up.png");
        image.scale(Train.WIDTH, LENGTH);
        setImage(image);
    }

    public void act() {
        Level1World world = (Level1World) getWorld();
        if (world == null) {
            return;
        }
        setLocation(getX(), getY() + world.getTrainSpeed());
        if (getY() >= world.getHeight()) {
            world.removeObject(this);
        }
    }
}
