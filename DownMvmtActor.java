import mayflower.*;

public class DownMvmtActor extends Actor {
    public void act() {
        World world = getWorld();
        if (world == null) {
            return;
        }

        // trains ramps and coins scroll at the same speed
        int speed = 1;
        if (world instanceof LevelWorld) {
            speed = ((LevelWorld) world).getTrainSpeed();
        }

        setLocation(getX(), getY() + speed);
        if (getY() >= world.getHeight()) {
            world.removeObject(this);
        }
    }
}
