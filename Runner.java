import mayflower.*;

public class Runner extends Actor {
    private static final int HIT_LENGTH = 48;
    private static final int FALL_LENGTH = 20;
    private static final int LANE_WIDTH = 64;
    private static final int LEFT_LANE_X = 72;
    private static final int RIGHT_LANE_X = 200;
    private static final int SHIFT_SPEED = 8;
    private static final int SHIFT_FRAME_TICKS = 6;
    private static final int SHIFT_POSE_TICKS = 3 * SHIFT_FRAME_TICKS;
    public static final int COINS_PER_WEB_BOX = 30;
    private static final int FULL_WEB_CHARGE = 3 * COINS_PER_WEB_BOX;
    private Animation idle;
    private Animation sprint;
    private Animation jump;
    private Animation slide;
    private MayflowerImage shootPose;
    private Animation fall;
    private MayflowerImage[] hitFrames = new MayflowerImage[6];
    private Animation right;
    private Animation left;
    private Action action = Action.IDLE;
    private Action shiftAction;
    private int idleTicks = 36;
    private int shiftTargetX;
    private int shiftPoseTicks;
    private boolean onTrain = false;
    private int score =0;
    private int lives = 3;
    private int fallTicks = 0;
    private int hitTicks = 0;
    public boolean restartLife = false;
    private int webCharge = 0;
    private int shootTicks = 0;

    public Runner() {
        score = 0;

        String[] idleImgs = {
            "img/idle-01.png",
            "img/idle-02.png",
            "img/idle-03.png"
        };
        idle = new Animation(12, idleImgs);
        idle.scale(60, 100);

        String[] sprintImgs = {"img/urgent-sprint-01.png","img/urgent-sprint-02.png", "img/urgent-sprint-03.png", "img/urgent-sprint-04.png","img/urgent-sprint-05.png", "img/urgent-sprint-06.png","img/urgent-sprint-07.png", "img/urgent-sprint-08.png"};
        sprint = new Animation(4, sprintImgs);
        sprint.scale(60, 100);

        String[] jumpImgs = {"img/tuck-jump-01.png","img/tuck-jump-02.png","img/tuck-jump-03.png","img/tuck-jump-04.png","img/tuck-jump-05.png","img/tuck-jump-06.png"};
        jump = new Animation(13, jumpImgs);
        jump.scale(60, 100);
        
        String[] slideImgs = {"img/baseball-slide-01.png","img/baseball-slide-02.png","img/baseball-slide-03.png","img/baseball-slide-04.png","img/baseball-slide-01.png","img/baseball-slide-05.png"};
        slide = new Animation(10, slideImgs);
        slide.scale(60, 100);
        
        shootPose = new MayflowerImage("img/hand-pose-04.png");
        shootPose.scale(60, 100);
        
        String[] fallImgs = {
            "img/fall-03.png",
            "img/fall-04.png",
            "img/fall-05.png",
            "img/fall-06.png",
            "img/fall-07.png",
            "img/fall-08.png",
        };
        fall = new Animation(3,fallImgs);
        fall.scale(60,100);

        for (int i = 0; i < hitFrames.length; i++) {
            hitFrames[i] = new MayflowerImage("img/train-hit-0" + (i + 1) + ".png");
            hitFrames[i].scale(60, 100);
        }
        
        String[] rightImgs = {
            "img/shift-right-01.png",
            "img/shift-right-02.png",
            "img/shift-right-03.png"
        };
        right = new Animation(SHIFT_FRAME_TICKS, rightImgs);
        right.scale(60,100);
        
        String[] leftImgs = {
            "img/shift-left-01.png",
            "img/shift-left-02.png",
            "img/shift-left-03.png"
        }; 
        left = new Animation(SHIFT_FRAME_TICKS, leftImgs);
        left.scale(60,100);
        
       setImage(idle.getCurrentImage());
    }
    

    public int getWebCharge() {
        return webCharge;
    }  

    public void resetWebCharge() {
        webCharge = 0;
    }
        
    public void act() {
        if (restartLife) {
            return;
        }
        // pause controls while gwen is falling from a hit
        if (hitTicks == 0) {
            checkMovement();
            checkCollisions();
        }
        if (hitTicks > 0) {
            updateAnimation(false, false);
            return;
        }
        if (Mayflower.isKeyPressed(Keyboard.KEY_SPACE)) {
            tryShoot();
        }
        updateAnimation(Mayflower.isKeyDown(Keyboard.KEY_UP),
                        Mayflower.isKeyDown(Keyboard.KEY_DOWN));
    }

    private void playHit() {
        int frame = (HIT_LENGTH - hitTicks) / 6;
        // only repeat the frames with dizzy stars
        if (frame >= 3) {
            frame = 3 + (frame - 3) % 3;
        }

        setImage(hitFrames[frame]);
        hitTicks--;
        if (hitTicks == 0) {
            restartLife = true;
        }
    }

    void tryShoot() {
        if (webCharge < FULL_WEB_CHARGE || restartLife || hitTicks > 0 || shootTicks > 0) {
            return;
        }

        // start the web at gwens hand
        int wristX = getX() + 44;
        int wristY = getY() + 17;
        LevelWorld world = (LevelWorld) getWorld();
        WebShot shot = new WebShot(wristY);
        world.addObject(shot, wristX - 40, wristY - 382);
        // empty the canister and keep the score
        resetWebCharge();
        shootTicks = 13;
    }

    public void setWebCharge(int charge) {
        webCharge = charge;
    }

    private void checkMovement() {
        // use the target lane if gwen is already shifting
        int laneX = shiftAction == null ? getX() : shiftTargetX;
        shiftTargetX = laneX;
        if (Mayflower.isKeyPressed(Keyboard.KEY_RIGHT)) {
            shiftTargetX = Math.min(laneX + LANE_WIDTH, RIGHT_LANE_X);
        } else if (Mayflower.isKeyPressed(Keyboard.KEY_LEFT)) {
            shiftTargetX = Math.max(laneX - LANE_WIDTH, LEFT_LANE_X);
        }

        int distance = shiftTargetX - getX();
        if (distance == 0) {
            if (shiftPoseTicks == 0) {
                shiftAction = null;
            }
            return;
        }

        Action direction = distance < 0 ? Action.SHIFT_LEFT : Action.SHIFT_RIGHT;
        if (shiftTargetX != laneX || shiftAction != direction) {
            // let the last pose finish after gwen reaches the rail
            shiftPoseTicks = SHIFT_POSE_TICKS;
        }
        shiftAction = direction;

        // move a few pixels each tick and stop at the center of the rail
        int step = Math.min(SHIFT_SPEED, Math.abs(distance));
        setLocation(getX() + (distance < 0 ? -step : step), getY());
    }

    private void checkCollisions() {
        
        
        // check the ramp first so gwen can get on the roof
        if (isTouching(Ramp.class)){
            onTrain =true;
        }
        else if (isTouching(Train.class)){
            System.out.println("touching train");
            if (!onTrain){
                lives--;
                hitTicks = HIT_LENGTH;
                shootTicks = 0;
                return;
            }
        }
        else{
            System.out.println("not touching train");
            if(onTrain){
                fallTicks = FALL_LENGTH;
                onTrain = false;
            }
        }

        Coin coin = getOneIntersectingObject(Coin.class);
        // only pick up coins on the same surface
        if (coin != null && coin.isOnRoof() == onTrain) {
            score++;
            webCharge = Math.min(FULL_WEB_CHARGE, webCharge + 1);
            getWorld().removeObject(coin);
        }
    }

    private void updateAnimation(boolean jumpPressed, boolean slidePressed) {
        if (hitTicks > 0) {
            action = Action.HIT;
        } else if (shootTicks > 0) {
            action = Action.WEB_SHOOTING;
            shootTicks--;
        } else if (fallTicks > 0) {
            action = Action.FALLING;
            fallTicks--;
        } else if (shiftPoseTicks > 0) {
            action = shiftAction;
        } else if (jumpPressed) {
            action = Action.JUMPING;
        } else if (slidePressed) {
            action = Action.SLIDING;
        } else if (idleTicks > 0) {
            action = Action.IDLE;
            idleTicks--;
        } else {
            action = Action.RUNNING;
        }

        if (action != Action.IDLE) {
            idleTicks = 0;
        }

        if (action == Action.IDLE) {
            setImage(idle.getCurrentImage());
        } else if (action == Action.RUNNING) {
            setImage(sprint.getCurrentImage());
        } else if (action == Action.SHIFT_LEFT || action == Action.SHIFT_RIGHT) {
            Animation shift = action == Action.SHIFT_LEFT ? left : right;
            int frame = (SHIFT_POSE_TICKS - shiftPoseTicks) / SHIFT_FRAME_TICKS;
            setImage(shift.getFrame(frame));
        } else if (action == Action.JUMPING) {
            setImage(jump.getCurrentImage());
        } else if (action == Action.SLIDING) {
            setImage(slide.getCurrentImage());
        } else if (action == Action.WEB_SHOOTING) {
            setImage(shootPose);
        } else if (action == Action.FALLING) {
            // hold the landing pose until the fall ends
            int frame = Math.min(5, (FALL_LENGTH - 1 - fallTicks) / 3);
            setImage(fall.getFrame(frame));
        } else if (action == Action.HIT) {
            playHit();
        }
        if (shiftPoseTicks > 0) {
            shiftPoseTicks--;
        }
    }

    public boolean restartLife(){
        return restartLife;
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
