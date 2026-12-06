import java.awt.Graphics2D;
import mayflower.MayflowerImage;

public class Train extends DownMvmtActor {
    public static final int CAR_LENGTH = 200;
    private static final int WIDTH = 60;
    private static final int RAMP_LENGTH = 50;

    public Train(WorldType type) {
        this(type, false);
    }

    public Train(WorldType type, boolean hasRamp) {
        String[] cityImages = {"img/train_roof_blue.png", "img/train_roof_green.png"};
        String[] snowImages = {"img/train_snow.png", "img/train_city.png"};
        String[] images = type == WorldType.CITY ? cityImages : snowImages;

        MayflowerImage car = new MayflowerImage(images[(int) (Math.random() * images.length)]);
        car.scale(WIDTH, CAR_LENGTH);
        if (hasRamp) {
            car = addFrontRamp(car);
        }
        setImage(car);
    }

    private MayflowerImage addFrontRamp(MayflowerImage car) {
        MayflowerImage ramp = new MayflowerImage("img/ramp_up.png");
        ramp.scale(WIDTH, RAMP_LENGTH);

        MayflowerImage combined = new MayflowerImage(WIDTH, CAR_LENGTH + RAMP_LENGTH);
        Graphics2D graphics = combined.getBufferedImage().createGraphics();
        try {
            graphics.drawImage(car.getBufferedImage(), 0, 0, null);
            // The bottom of the sprite is the leading end on screen.
            graphics.drawImage(ramp.getBufferedImage(), 0, CAR_LENGTH, null);
        } finally {
            graphics.dispose();
        }
        return combined;
    }

    @Override
    public void act() {
        if (getWorld() == null) {
            return;
        }

        int speed = 1;
        if (getWorld() instanceof Level1World) {
            speed = ((Level1World) getWorld()).getTrainSpeed();
        }
        setLocation(getX(), getY() + speed);

        if (getY() >= 600) {
            getWorld().removeObject(this);
        }
    }
}
