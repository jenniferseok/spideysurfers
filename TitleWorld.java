import mayflower.*;

public class TitleWorld extends World {
    public TitleWorld() {
        MayflowerImage background = new MayflowerImage("img/start_screen.png");
        background.scale(getWidth(), getHeight());
        setBackground(background);
    }

    public void act() {
        if (Mayflower.isKeyDown(Keyboard.KEY_SPACE)) {
            Mayflower.setWorld(new Level1World());
        }
    }
}