import mayflower.*;

public class Spot extends Actor {
    private Animation spotRun;
    private int lane = 1;
    private int moveTicks = 55;

    public Spot() {
        String[] spotImgs = {
            "img/spot-run-01.png",
            "img/spot-run-02.png",
            "img/spot-run-03.png",
            "img/spot-run-04.png",
            "img/spot-run-05.png",
            "img/spot-run-06.png",
            "img/spot-run-07.png",
            "img/spot-run-08.png"
        };
        spotRun = new Animation(7, spotImgs);
        spotRun.scale(64, 100);
        setImage(spotRun.getCurrentImage());
    }

    public void act() {
        if (getWorld() == null) {
            return;
        }

        if (moveTicks > 0) {
            moveTicks--;
        } else {
            // choose one of the other two lanes
            lane = (lane + 1 + (int) (Math.random() * 2)) % 3;
            setLocation(70 + 64 * lane, getY());
            moveTicks = 44 + (int) (Math.random() * 35);
        }

        setImage(spotRun.getCurrentImage());
    }
}
