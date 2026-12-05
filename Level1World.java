import mayflower.*;

public class Level1World extends World {
    private String[][] tiles;
    private Runner player;
    public WorldType type = WorldType.CITY;

    public Level1World() {
        setPaintOrder(Sidewalk.class, Railway.class,Runner.class);
        if (type == WorldType.CITY){
            setBackground("img/city_bg.png");
        }
        else{
            setBackground("img/snow_bg.png");
        }
        
        tiles = new String[12][9];
        buildWorld();
        
        player = new Runner();
        addObject(player, 126, 400);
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

    public void act() {
        showText("Score: " + player.getScore(), 20, 30, Color.WHITE);

        if (player.getX() > 750) {
            Mayflower.setWorld(new Level2World(player.getScore()));
        }
        
        if (player.getY() > 600) {
            Mayflower.setWorld(new GameOverWorld(false, player.getScore()));
        }
        
        if ((int) (Math.random() *25) == 1){
            addObject(new Train(), 70, 0);
        }
    }
}