import mayflower.*;

public class WebShot extends Actor {
    private MayflowerImage[] frames = new MayflowerImage[5];
    private int[] tipOffsets = {328, 263, 188, 113, 38};
    private int age = 0;
    private int tipY;
    private boolean hit = false;

    public WebShot(int wristY) {
        for (int i = 0; i < frames.length; i++) {
            frames[i] = new MayflowerImage("img/web-shot-0" + (i + 1) + ".png");
        }
        tipY = wristY;
        setImage(frames[0]);
    }

    public void act() {
        LevelWorld world = (LevelWorld) getWorld();
        if (world == null || hit) {
            return;
        }

        // show longer frames first then move the full web up
        int frame = Math.min(4, age / 3);
        setImage(frames[frame]);
        if (age >= 15) {
            setLocation(getX(), getY() - 28);
        }

        // check the path of the tip so a fast shot can still hit
        int oldTipY = tipY;
        tipY = getY() + tipOffsets[frame];
        int tipX = getX() + 24;
        age++;

        for (Spot spot : world.getObjects(Spot.class)) {
            boolean linedUp = Math.abs(tipX - spot.getCenterX()) <= 15;
            boolean reached = tipY <= spot.getY() + spot.getHeight() - 8
                    && oldTipY >= spot.getY() + 12;
            if (linedUp && reached) {
                hit = true;
                setImage("img/web-hit.png");
                setLocation(spot.getCenterX() - getWidth() / 2,
                            spot.getCenterY() - getHeight() / 2);
                world.startWebWin();
                return;
            }
        }

        if (getY() + getHeight() <= 0) {
            world.removeObject(this);
        }
    }
}
