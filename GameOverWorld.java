import mayflower.*;

public class GameOverWorld extends World {
    public GameOverWorld(boolean didWin, int finalScore) {
        String file = didWin ? "img/win_bg.png" : "img/lost_bg.png";
        MayflowerImage background = new MayflowerImage(file);
        background.scale(getWidth(), getHeight());
        setBackground(background);

        if (didWin) {
            showText("YOU WIN!", 28, 100, 236, new Color(0, 103, 96));
        } else {
            showText("GAME OVER...", 28, 79, 236, new Color(172, 0, 71));
        }

        showText("Final Score: " + finalScore, 20, 95, 282, Color.BLACK);
        showText("Press R to Play Again", 18, 86, 331, Color.DARK_GRAY);
    }

    public void act() {
        if (Mayflower.isKeyDown(Keyboard.KEY_R)) {
            Mayflower.setWorld(new TitleWorld());
        }
    }
}