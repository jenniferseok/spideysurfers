import mayflower.*;

public class GameOverWorld extends World {
    public GameOverWorld(boolean didWin, int finalScore) {
        setBackground("img/gameover_bg.png");
        
        if (didWin) {
            showText("YOU WIN!", 300, 200, Color.GREEN);
        } else {
            showText("GAME OVER - YOU LOSE!", 220, 200, Color.RED);
        }
        
        showText("Final Score: " + finalScore, 280, 270, Color.WHITE);
        showText("Press R to Play Again", 250, 350, Color.YELLOW);
    }

    public void act() {
        if (Mayflower.isKeyDown(Keyboard.KEY_R)) {
            Mayflower.setWorld(new TitleWorld());
        }
    }
}