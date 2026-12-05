import mayflower.*;

public class TitleWorld extends World {
    public TitleWorld() {
        setBackground("img/snow_bg.png");
        
        showText("SUBWAY RUNNER", 250, 200, Color.YELLOW);
        showText("Press SPACE to Start", 260, 300, Color.WHITE);
    }

    public void act() {
        if (Mayflower.isKeyDown(Keyboard.KEY_SPACE)) {
            Mayflower.setWorld(new Level1World());
        }
    }
}