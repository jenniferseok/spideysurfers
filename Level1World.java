import mayflower.*;

public class Level1World extends World {
    private static final int CAR_GAP = 160;
    private static final int MAX_TRAIN_SPEED = 8;
    private static final int LANE_CHANGE_GAP = 110 + 24 * MAX_TRAIN_SPEED;
    private String[][] tiles;
    private Runner player;
    public WorldType type = WorldType.CITY;
    private int rowsLeft = 0;
    private boolean shortSet;
    private int ticks = 0;
    private int spawnDist = 120;
    private int leadLane;
    private int openLane = (int) (Math.random() * 3);
    private int soloRow;
    private int stagger;

    public Level1World() {
        setPaintOrder(Sidewalk.class, Railway.class,Train.class, Runner.class);
        if (type == WorldType.CITY){
            setBackground("img/city_bg.png");
        }
        else{
            setBackground("img/snow_bg.png");
        }
        
        tiles = new String[12][9];
        buildWorld();
        
        player = new Runner();
        addObject(player, 131, 400);
        System.out.println(getObjects(Runner.class).size());
    }

    private void buildWorld() {
        int[] columnX = {0, 48, 70, 134, 198, 262, 284};

        for (int r = 0; r < tiles.length; r++) {
            for (int c = 0; c < tiles[r].length; c++) {
                if (c == 0 || c == 6) {
                    tiles[r][c] = "sidewalk";
                } else if (c >= 2 && c <= 4) {
                    tiles[r][c] = "railway";
                } else {
                    tiles[r][c] = "empty";
                }

                if (tiles[r][c].equals("sidewalk")) {
                    addObject(new Sidewalk(type), columnX[c], r * 64);
                } else if (tiles[r][c].equals("railway")) {
                    addObject(new Railway(), columnX[c], r * 64);
                }
            }
        }
    }
    public int getTrainSpeed() {
        return Math.min(MAX_TRAIN_SPEED, 3 + ticks / 600);
    }
    
    public void trainSet() {
        ticks++;
        int speed = getTrainSpeed();
        spawnDist -= speed;

        if (spawnDist > 0) {
            return;
        }

        boolean firstRow = rowsLeft == 0;
        if (firstRow) {
            openLane = (openLane + 1 + (int) (Math.random() * 2)) % 3;
            leadLane = (openLane + 1 + (int) (Math.random() * 2)) % 3;
            shortSet = Math.random() < 0.65;
            rowsLeft = shortSet ? 2 : 3;
            soloRow = 1 + (int) (Math.random() * rowsLeft);
            stagger = Math.random() < 0.5 ? 48 : 80;
        }

        boolean hasRamp = firstRow && Math.random() < 0.33;
        Train train = new Train(type, hasRamp);
        int length = train.getHeight();
        int spawnY = -length - spawnDist - speed;
        addObject(train, 72 + 64 * leadLane, spawnY);
        boolean hasSecond = rowsLeft != soloRow;
        if (hasSecond) {
            int otherLane = 3 - openLane - leadLane;
            addObject(new Train(type, hasRamp), 72 + 64 * otherLane,
                    spawnY - stagger);
        }
        rowsLeft--;
        int gap = !shortSet && Math.random() < 0.5 ? CAR_GAP : 0;
        if (rowsLeft == 0) {
            gap = LANE_CHANGE_GAP + (hasSecond ? stagger : 0);
        }
        spawnDist += length + gap;
    }
    

    public void act() {
        showText("Score: " + player.getScore(), 20, 30, Color.WHITE);

        if (player.getX() > 750) {
            Mayflower.setWorld(new Level2World(player.getScore()));
        }
        
        if (player.getY() > 600) {
            Mayflower.setWorld(new GameOverWorld(false, player.getScore()));
        }
        
        trainSet();

    }
}
