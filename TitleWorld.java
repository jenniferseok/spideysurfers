import mayflower.*;

public class TitleWorld extends World {
    public TitleWorld() {
        MayflowerImage background = new MayflowerImage("img/start_screen.png");
        background.scale(getWidth(), getHeight());
        setBackground(background);
    }

    public void act() {
        if (Mayflower.isKeyDown(Keyboard.KEY_1)) {
            Mayflower.setWorld(new Level1World(WorldType.CITY));
        }
        if (Mayflower.isKeyDown(Keyboard.KEY_2)) {
            Mayflower.setWorld(new Level1World(WorldType.SNOW));
        }
    }
}