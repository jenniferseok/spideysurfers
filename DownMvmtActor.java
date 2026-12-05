import mayflower.*;

public class DownMvmtActor extends Actor
{
    /**
     * Constructor for objects of class GravityActor
     */
    public DownMvmtActor()
    {
        
    }
    
    public void act(){
        setLocation(getX(), getY() - 5);
        setLocation(getX(), getY() + 5);

    }
}