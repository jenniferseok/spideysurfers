
/**
 * Write a description of class Train here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Train extends DownMvmtActor
{
    private Animation city;
    private Animation snow;
    private Animation ramp;
    private Animation currentAnimation;
    public Train()
    {
        String[] trainCityImgs = {"img/train_roof_blue.png","img/train_roof_green.png"};
        city = new Animation(10, trainCityImgs);
        city.scale(400, 400);
        
        String[] trainSnowImgs = {"img/train_snow.png","img/train_city.png"};
        snow = new Animation(10, trainSnowImgs);
        snow.scale(400, 400);
        
        String[] rampImg = {"img/ramp_up.png"};
        ramp = new Animation(10,rampImg);
        ramp.scale(400,400);
    }

  /**  public void setAnimation(WorldType type) {
        if(WorldType.CITY == type)
            currentAnimation = city;
        if(WorldType.SNOW == type)
            currentAnimation = snow;
        setImage(currentAnimation.getCurrentImage());
    }
    public void act(){
        setAnimation(WorldType.SNOW);
        super.act();
    } **/
}