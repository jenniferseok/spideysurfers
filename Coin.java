import mayflower.*;

public class Coin extends DownMvmtActor {
    private final boolean onRoof;

    public Coin(boolean onRoof) {
        this.onRoof = onRoof;

        MayflowerImage image = new MayflowerImage("img/gwen_token.png");
        image.scale(28, 28);
        setImage(image);
    }

    public boolean isOnRoof() {
        return onRoof;
    }
}
