import mayflower.*;

public class Animation {
    private MayflowerImage[] frames;
    private int currentFrame;
    private int delay;
    private int counter;

    public Animation(int speed, String[] filenames) {
        delay = speed;
        frames = new MayflowerImage[filenames.length];
        for (int i = 0; i < filenames.length; i++) {
            frames[i] = new MayflowerImage(filenames[i]);
        }
        currentFrame = 0;
        counter = 0;
    }

    public void scale(int width, int height) {
        for (int i = 0; i < frames.length; i++) {
            frames[i].scale(width, height);
        }
    }

    public MayflowerImage getFrame(int index) {
        return frames[index];
    }

    public MayflowerImage getCurrentImage() {
        counter++;
        if (counter >= delay) {
            // go back to the first frame after the last one
            currentFrame = (currentFrame + 1) % frames.length;
            counter = 0;
        }
        return frames[currentFrame];
    }
}
