import mayflower.*;

public class Runner extends Actor {
    private Animation sprint;
    private Animation jump;
    private Animation slide;
    private Animation hand;
    private Animation currentAnimation;
    private int score;

    public Runner() {
        score = 0;

        String[] sprintImgs = {"animations/gwen/sprint/urgent-sprint-01.png","animations/gwen/sprint/urgent-sprint-02.png", "animations/gwen/sprint/urgent-sprint-03.png", "animations/gwen/sprint/urgent-sprint-04.png","animations/gwen/sprint/urgent-sprint-05.png", "animations/gwen/sprint/urgent-sprint-06.png","animations/gwen/sprint/urgent-sprint-07.png", "animations/gwen/sprint/urgent-sprint-08.png"};
        sprint = new Animation(4, sprintImgs);
        sprint.scale(64, 110);

        String[] jumpImgs = {"animations/gwen/jump/tuck-jump-01.png","animations/gwen/jump/tuck-jump-02.png","animations/gwen/jump/tuck-jump-03.png","animations/gwen/jump/tuck-jump-04.png","animations/gwen/jump/tuck-jump-05.png","animations/gwen/jump/tuck-jump-06.png"};
        jump = new Animation(10, jumpImgs);
        jump.scale(70, 100);
        
        String[] slideImgs = {"animations/gwen/slide/baseball-slide-01.png","animations/gwen/slide/baseball-slide-02.png","animations/gwen/slide/baseball-slide-03.png","animations/gwen/slide/baseball-slide-04.png","animations/gwen/slide/baseball-slide-01.png","animations/gwen/slide/baseball-slide-05.png"};
        slide = new Animation(10, slideImgs);
        slide.scale(70, 100);
        
        String[] handImgs = {"animations/gwen/hand-pose/hand-pose-01.png","animations/gwen/hand-pose/hand-pose-02.png","animations/gwen/hand-pose/hand-pose-03.png","animations/gwen/hand-pose/hand-pose-04.png","animations/gwen/hand-pose/hand-pose-05.png"};
        slide = new Animation(10, handImgs);
        slide.scale(70, 100);
        
       currentAnimation = sprint;
       setImage(currentAnimation.getCurrentImage());
    }

    public void act() {
        checkMovement();
        checkCollisions();
        updateAnimation();
    }

    private void checkMovement() {
        if (Mayflower.isKeyPressed(Keyboard.KEY_RIGHT)) {
            setLocation(Math.min(getX() + 64, 195), getY());
        } else if (Mayflower.isKeyPressed(Keyboard.KEY_LEFT)) {
            setLocation(Math.max(getX() - 64, 67), getY());
        }

    }


    private void checkCollisions() {
        if (isTouching(Star.class)) {
            Actor star = getOneIntersectingObject(Star.class);
            getWorld().removeObject(star);
            score *=2;
        }

    }

    private void updateAnimation() {
        if (Mayflower.isKeyDown(Keyboard.KEY_UP)) {
            currentAnimation = jump;
        }
        else if (Mayflower.isKeyDown(Keyboard.KEY_DOWN)){
            currentAnimation = slide;
        }
        else {
            currentAnimation = sprint;
        }
        setImage(currentAnimation.getCurrentImage());
}

    public int getScore() {
        return score;
    }
    
    public void setScore(int s) {
        score = s;
    }
}