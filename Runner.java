import mayflower.*;

public class Runner extends Actor {
    private Animation sprint;
    private Animation jump;
    private Animation slide;
    private Animation hand;
    private Animation fall;
    private Animation currentAnimation;
    private boolean onTrain = false;
    private boolean jumped= false;
    private int score =0;
    private int lives = 3;
    private int fallTicks = 0;

    public Runner() {
        score = 0;

        String[] sprintImgs = {"animations/gwen/sprint/urgent-sprint-01.png","animations/gwen/sprint/urgent-sprint-02.png", "animations/gwen/sprint/urgent-sprint-03.png", "animations/gwen/sprint/urgent-sprint-04.png","animations/gwen/sprint/urgent-sprint-05.png", "animations/gwen/sprint/urgent-sprint-06.png","animations/gwen/sprint/urgent-sprint-07.png", "animations/gwen/sprint/urgent-sprint-08.png"};
        sprint = new Animation(4, sprintImgs);
        sprint.scale(64, 100);

        String[] jumpImgs = {"animations/gwen/jump/tuck-jump-01.png","animations/gwen/jump/tuck-jump-02.png","animations/gwen/jump/tuck-jump-03.png","animations/gwen/jump/tuck-jump-04.png","animations/gwen/jump/tuck-jump-05.png","animations/gwen/jump/tuck-jump-06.png"};
        jump = new Animation(10, jumpImgs);
        jump.scale(64, 100);
        
        String[] slideImgs = {"animations/gwen/slide/baseball-slide-01.png","animations/gwen/slide/baseball-slide-02.png","animations/gwen/slide/baseball-slide-03.png","animations/gwen/slide/baseball-slide-04.png","animations/gwen/slide/baseball-slide-01.png","animations/gwen/slide/baseball-slide-05.png"};
        slide = new Animation(10, slideImgs);
        slide.scale(64, 100);
        
        String[] handImgs = {"animations/gwen/hand-pose/hand-pose-01.png","animations/gwen/hand-pose/hand-pose-02.png","animations/gwen/hand-pose/hand-pose-03.png","animations/gwen/hand-pose/hand-pose-04.png","animations/gwen/hand-pose/hand-pose-05.png"};
        hand = new Animation(10, handImgs);
        hand.scale(64, 100);
        
        String[] fallImgs = {
            "animations/gwen/fall/fall-03.png",
            "animations/gwen/fall/fall-04.png",
            "animations/gwen/fall/fall-05.png",
            "animations/gwen/fall/fall-06.png",
            "animations/gwen/fall/fall-07.png",
            "animations/gwen/fall/fall-08.png",
        };
        fall = new Animation(3,fallImgs);
        fall.scale(64,100);
        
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
        
        
        if (isTouching(Ramp.class)){
            onTrain =true;
        }
        else if (isTouching(Train.class)){
            System.out.println("touching train");
            if (!onTrain){
                lives--;
            }
        }
        else{
            System.out.println("not touching train");
            if(onTrain){
                fallTicks = 20;
                onTrain = false;
            }
        }
        

    }

    private void updateAnimation() {
        if (fallTicks > 0) {
            setImage(fall.getCurrentImage());
            fallTicks--;
            return;
        }
        if (Mayflower.isKeyDown(Keyboard.KEY_UP)) {
            currentAnimation = jump;
            jumped = true;
        }
        else if (Mayflower.isKeyDown(Keyboard.KEY_DOWN)){
            currentAnimation = slide;
        }
        else {
            currentAnimation = sprint;
        }
        setImage(currentAnimation.getCurrentImage());
    }
    public int getLives(){
        return lives;
    }
    public int getScore() {
        return score;
    }
    
    public void setScore(int s) {
        score = s;
    }
    public void setLives(int l){
        lives = l;
    }
}