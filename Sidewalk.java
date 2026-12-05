import mayflower.*;

public class Sidewalk extends Actor {
    public Sidewalk(WorldType type) {
        MayflowerImage img;
        if (type == WorldType.CITY){
            img = new MayflowerImage("img/side_wall_red_brick.png");
        }
        if (type == WorldType.DESERT){
            img = new MayflowerImage("img/side_wall_desert_stone.png");
        }
        else{
            img = new MayflowerImage("img/side_wall_snow_brick.png");
        }
        img.scale(48, 64);
        setImage(img);
    }
    public void act() {}
}