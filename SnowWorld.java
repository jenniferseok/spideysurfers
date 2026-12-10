public class SnowWorld extends LevelWorld {
    private static final char[][] TILES = {
        {'P', 'R', 'R', 'R', 'W'},
        {'W', 'R', 'R', 'R', 'W'},
        {'W', 'R', 'R', 'R', 'P'},
        {'W', 'R', 'R', 'R', 'W'}
    };

    public SnowWorld() {
        super(WorldType.SNOW, TILES, 7, 15, 300);
    }

    protected LevelWorld newRun() {
        return new SnowWorld();
    }
}
