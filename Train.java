import mayflower.MayflowerImage;

public class Train extends DownMvmtActor {
    public static final int CAR_LENGTH = 200;
    public static final int WIDTH = 60;

    public Train(WorldType type) {
        String[] cityImages = {"img/train_roof_blue.png", "img/train_roof_green.png"};
        String[] snowImages = {"img/train_snow.png", "img/train_city.png"};
        String[] images = type == WorldType.CITY ? cityImages : snowImages;

        MayflowerImage car = new MayflowerImage(images[(int) (Math.random() * images.length)]);
        car.scale(WIDTH, CAR_LENGTH);
        setImage(car);
    }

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
