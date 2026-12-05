import mayflower.*;

public class Level2World extends World {
    private String[][] tiles;
    private Runner player;

    public Level2World(int previousScore) {
        setBackground("img/subway_bg2.png");
        
        tiles = new String[6][8];
        buildWorld();
        
        player = new Runner();
        player.setScore(previousScore);
        addObject(player, 50, 300);
    }

    private void buildWorld() {
        for (int r = 0; r < tiles.length; r++) {
            for (int c = 0; c < tiles[0].length; c++) {
                tiles[r][c] = "";
            }
        }

        tiles[5][0] = "ground";
        tiles[5][1] = "ground";
        tiles[5][3] = "ground";
        tiles[5][6] = "ground";
        tiles[5][7] = "ground";

        tiles[3][2] = "coin";
        tiles[2][4] = "coin";
        tiles[3][5] = "coin";

        for (int r = 0; r < tiles.length; r++) {
            for (int c = 0; c < tiles[0].length; c++) {
                if (tiles[r][c].equals("ground")) {
                //    addObject(new Block(), c * 100, r * 100);
                } else if (tiles[r][c].equals("coin")) {
                    addObject(new Star(), c * 100 + 30, r * 100 + 30);
                }
            }
        }
    }

    public void act() {
        showText("Score: " + player.getScore(), 20, 30, Color.WHITE);

        if (player.getX() > 750) {
            Mayflower.setWorld(new GameOverWorld(true, player.getScore()));
        }

        if (player.getY() > 600) {
            Mayflower.setWorld(new GameOverWorld(false, player.getScore()));
        }
    }
}