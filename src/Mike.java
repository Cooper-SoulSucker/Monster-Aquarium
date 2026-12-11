import java.awt.*;

public class Mike {
    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;
    public Rectangle hitbox;
    public boolean isCrashing;

    public Mike(int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx = 3;
        dy = 4;
        width = 90;
        height = 90;
        isAlive = true;
        hitbox = new Rectangle(xpos, ypos, width, height);
        isCrashing = false;

    } // constructor

    public void move() {
        bounce();
        xpos = xpos + dx;
        ypos = ypos + dy;
        System.out.println(xpos);
        hitbox = new Rectangle(xpos, ypos, width, height);

    }
    public void bounce(){
        if(xpos>910){
            dx= -dx;
        }
        if(xpos<0){
            dx=-dx;
        }
        if(ypos>650){
            dy= -dy;
        }
        if(ypos<0){
            dy=-dy;
        }
    }

}
