import java.awt.Color;
import java.awt.Graphics2D;
import java.util.*;

public class Ball extends Sprite implements Collidable{
	public Ball(int x, int y, int width, int height) {
		super(x, y, width, height);
}
	@Override 
	public void draw(Graphics2D graphics) {
		//Skapar bollen
		graphics.setColor(Color.cyan);
		graphics.fillOval(getX(), getY(), getWidth(), getHeight());	
		graphics.setColor(Color.white);
		if(Const.isRunning) {
		graphics.drawString("Life:"+ Const.liv, Const.life_posX,Const.life_posY);}	}
	
	@Override
	public void update(Keyboard keyboard) {
		checkWall();
		movement();
		if(Const.liv ==0) {
			Const.isRunning =false;
		}
	}
		//Kollar kollisionen med det objeketet som man skickar in 
	@Override
		public boolean isCollision(Collidable otherObject)
		{
		boolean collide = (this.getX() < otherObject.getX() + otherObject.getWidth() &&
                this.getX() + this.getWidth() > otherObject.getX() &&
                this.getY() < otherObject.getY() + otherObject.getHeight() &&
                this.getY() + this.getHeight() > otherObject.getY());
		
			if (collide) {

				Const.directionHeight = !Const.directionHeight; 
			}
			return collide;
			
		}
		//Kollar om den träffar en vägg
		private void checkWall() {
		if(this.getX() >= Const.borderwidth-getWidth()) {
			Const.directionSide = false;
			}
		else if(this.getX() <= Const.wall) {
			Const.directionSide = true;		}
		
		//height direction 
		if(this.getY() >= Const.borderheight-getHeight()) {
			reset();
			Const.liv = Const.liv-1;}
		else if(this.getY() <= Const.wall) {
			Const.directionHeight=true;		}
	}
	// Hur den rör sig 
	public void movement() {
		//Bredd
		if(Const.directionSide == true) {
			setX(getX()+Const.ballspeed);		}
		else if(Const.directionSide == false) {
			setX(getX()-Const.ballspeed);		}
		// Höjd
		if(Const.directionHeight == false) {
			setY(getY()-Const.ballspeed);
		}
		else if(Const.directionHeight == true){
			setY(getY()+Const.ballspeed);
		}
	}
	// Tillbaks till startpositionen
	public void reset() {
		setX(Const.ballX);
		setY(Const.ballY);
		Const.directionSide = true;
		Const.directionHeight =false;
	}

}