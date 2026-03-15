import java.awt.Color;

public class RedBox extends ColoredBox implements Collidable {
	public RedBox(int x, int y, int width, int height) {
	super(x, y, width, height, Color.red);
}
	@Override
	public void update(Keyboard keyboard) {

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