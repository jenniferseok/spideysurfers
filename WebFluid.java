import mayflower.*;

public class WebFluid extends Actor {
    private final Runner player;
    private int shownBoxes = -1;

    private final String[] images = {
        "img/web_fluid_empty.png",
        "img/web_fluid_1of3.png",
        "img/web_fluid_2of3.png",
        "img/web_fluid.png"
    };

    public WebFluid(Runner player) {
        this.player = player;
        act();
    }

    public void act() {
        // each group of coins lights up one box
        int filledBoxes = Math.min(3, player.getWebCharge() / Runner.COINS_PER_WEB_BOX);

        if (filledBoxes != shownBoxes) {
            MayflowerImage image = new MayflowerImage(images[filledBoxes]);
            image.scale(90, 110);
            setImage(image);
            shownBoxes = filledBoxes;
        }
    }
}