import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Jugador que se mueve dando círculos.
 */
public class Player extends Actor
{
    private int turnSpeed = 4;
    private int moveSpeed = 2;
    /**
      * Act - do whatever the Player wants to do
      * the "Act" or "Run" button gets pressed in
      */
       public void act()
      {
            //Add your action cado here
            if(Greenfoot.mouseClicked(null)){
            //turn(turnSpeed);
            int mouseX = Greenfoot.getMouseInfo().getX();
            int mouseY = Greenfoot.getMouseInfo().getY();
            turnTowards(mouseX, mouseY);
            move(moveSpeed);
        }
        
        
        if(Greenfoot.isKeyDown("left")){
            turn(turnSpeed);
        }
        if(Greenfoot.isKeyDown("right")){
            turn(-turnSpeed);
        }
        if(Greenfoot.isKeyDown("up")){
            move(moveSpeed);
        }  
        if(Greenfoot.isKeyDown("down")){
            move(-moveSpeed);
        }
    }        
}
