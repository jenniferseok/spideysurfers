import mayflower.*;

public abstract class LevelWorld extends World {
    private static final int CAR_GAP = 160;
    private final WorldType type;
    private final int startSpeed;
    private final int maxSpeed;
    private final int speedUpTicks;
    private final Runner player;
    private int ticks = 0;
    private int webHitTicks = 0;
    private int spawnDist = 120;
    private int openLane = (int) (Math.random() * 3);

    protected LevelWorld(WorldType type, char[][] tiles, int startSpeed,
                         int maxSpeed, int speedUpTicks) {
        this.type = type;
        this.startSpeed = startSpeed;
        this.maxSpeed = maxSpeed;
        this.speedUpTicks = speedUpTicks;

        setPaintOrder(Sidewalk.class, Railway.class, Train.class, Ramp.class,
                      Coin.class, Spot.class, Runner.class, WebShot.class, WebFluid.class);
        setBackground(type == WorldType.CITY ? "img/city_bg.png" : "img/snow_bg.png");
        buildWorld(tiles);

        player = new Runner();
        addObject(player, 136, 400);
        addObject(new Spot(), 134, 20);
        addObject(new WebFluid(player), getWidth() - 90, 10);
    }

    protected abstract LevelWorld newRun();

    // repeat the map rows down the screen
    private void buildWorld(char[][] tiles) {
        int[] columnX = {0, 70, 134, 198, 284};

        for (int row = 0; row * 64 < getHeight(); row++) {
            char[] tileRow = tiles[row % tiles.length];
            for (int col = 0; col < tileRow.length; col++) {
                int x = columnX[col];
                int y = row * 64;
                if (tileRow[col] == 'R') {
                    addObject(new Railway(), x, y);
                } else if (tileRow[col] == 'P') {
                    addObject(new Sidewalk(type, true), x + 8, y + 3);
                } else if (tileRow[col] == 'W') {
                    addObject(new Sidewalk(type), x, y);
                }
            }
        }
    }

    public int getTrainSpeed() {
        return Math.min(maxSpeed, startSpeed + ticks / speedUpTicks);
    }

    public void trainSet() {
        ticks++;
        int speed = getTrainSpeed();
        // use distance so the gap stays the same when trains speed up
        spawnDist -= speed;

        if (spawnDist > 0) {
            return;
        }

        // save one lane for gwen and use the other two for trains
        openLane = (openLane + 1 + (int) (Math.random() * 2)) % 3;
        int leadLane = (openLane + 1 + (int) (Math.random() * 2)) % 3;
        // the lane numbers are 0 1 and 2 so they add up to 3
        int otherLane = 3 - openLane - leadLane;

        // snow has three connected cars in each set
        int rows = type == WorldType.SNOW || Math.random() >= 0.65 ? 3 : 2;
        // one row only has one train
        int soloRow = (int) (Math.random() * rows);
        int stagger = Math.random() < 0.5 ? 48 : 80;
        boolean hasRamp = rows == 3 || Math.random() < 0.75;

        int distance = Train.CAR_LENGTH;
        if (hasRamp) {
            distance += Ramp.LENGTH;
        }

        for (int row = 0; row < rows; row++) {
            int y = -distance - spawnDist - speed;
            boolean ramp = row == 0 && hasRamp;
            // the connected car can get coins if gwen can reach it
            boolean followCoins = row == 1 && rows == 2 && hasRamp
                    && Math.random() < 0.30;

            addTrain(leadLane, y, ramp, followCoins);
            spawnCoins(openLane, y, false);

            if (row != soloRow) {
                // start the second train farther up so it comes in later
                addTrain(otherLane, y - stagger, ramp, false);
            }

            if (row < rows - 1) {
                distance += Train.CAR_LENGTH;
                if (type == WorldType.CITY && rows == 3 && Math.random() < 0.5) {
                    distance += CAR_GAP;
                }
            }
        }

        // leave enough room for two lane changes at top speed
        int laneChangeGap = 110 + 24 * maxSpeed;
        spawnDist += distance + laneChangeGap;
        if (soloRow != rows - 1) {
            spawnDist += stagger;
        }
    }

    private void addTrain(int lane, int y, boolean ramp, boolean roofCoins) {
        int x = 72 + 64 * lane;
        addObject(new Train(type), x, y);

        if (ramp) {
            addObject(new Ramp(), x, y + Train.CAR_LENGTH);
        }
        if (ramp || roofCoins) {
            spawnCoins(lane, y, true);
        }
    }

    // space the coins so they dont overlap
    private void spawnCoins(int lane, int y, boolean onRoof) {
        int x = 88 + 64 * lane;
        int count = 4;

        for (int i = 0; i < count; i++) {
            addObject(new Coin(onRoof), x, y + 10 + 32 * i);
        }
    }

    public void startWebWin() {
        webHitTicks = 12;
    }

    public void act() {
        if (webHitTicks > 0) {
            webHitTicks--;
            if (webHitTicks == 0) {
                Mayflower.setWorld(new WinWorld(player.getScore()));
            }
            return;
        }

        
        showText("Score: " + player.getScore(), 20, 30, Color.BLACK);
        showText("Lives: " + player.getLives(), 20, 60, Color.BLACK);

        trainSet();

        if (player.restartLife()) {
            if (player.getLives() <= 0) {
                Mayflower.setWorld(new LoseWorld(player.getScore()));
            } else {
                // keep the score lives and web charge after a hit
                LevelWorld next = newRun();
                next.player.setScore(player.getScore());
                next.player.setLives(player.getLives());
                next.player.setWebCharge(player.getWebCharge());
                Mayflower.setWorld(next);
            }
        }

    }
}
