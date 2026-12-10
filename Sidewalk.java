import mayflower.*;

public class Sidewalk extends Actor {
    public Sidewalk(WorldType type) {
        this(type, false);
    }

    public Sidewalk(WorldType type, boolean pine) {
        MayflowerImage img;
        if (pine) {
            img = new MayflowerImage("img/snow_pine.png");
        } else if (type == WorldType.CITY) {
            img = new MayflowerImage("img/side_wall_red_brick.png");
        } else {
            img = new MayflowerImage("img/side_wall_snow_brick.png");
        }
        img.scale(pine ? 32 : 48, pine ? 58 : 64);
        setImage(img);
    }
    public void act() {}
}
