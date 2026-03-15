import java.awt.Color;

public class BlueBox extends ColoredBox implements Collidable {
	public BlueBox(int x, int y, int width, int height) {
	super(x, y, width, height, Color.blue);
}	
	//Kollar kollision
	public boolean isCollision(Collidable otherObject)
	{
	boolean collide = (this.getX() < otherObject.getX() + otherObject.getWidth() &&
            this.getX() + this.getWidth() > otherObject.getX() &&
            this.getY() < otherObject.getY() + otherObject.getHeight() &&
            this.getY() + this.getHeight() > otherObject.getY());
	//Om den blir träffad ändrar den riktning på bollen 
		if (collide) {

			Const.directionHeight = !Const.directionHeight; 
		}
		return collide;
		
	}
}