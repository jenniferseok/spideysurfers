public class CityWorld extends LevelWorld {
    private static final char[][] TILES = {
        {'W', 'R', 'R', 'R', 'W'}
    };

    public CityWorld() {
        super(WorldType.CITY, TILES, 5, 12, 480);
    }

    protected LevelWorld newRun() {
        return new CityWorld();
    }
}
