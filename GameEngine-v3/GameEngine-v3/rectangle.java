import java.awt.Color;
import java.awt.Graphics2D;
import java.util.*;

// Racket
public class rectangle extends Sprite implements Collidable {
public rectangle (int y, int x, int width, int height) {
		super(x,y,width,height);
	}
	@Override
	public void draw(Graphics2D graphics) {
		//Ritar
		graphics.setColor(Color.gray);
		graphics.fillRect(getX(), getY(), getWidth(), getHeight());
		graphics.setColor(Color.black);
		graphics.drawString("TG", getX()+(getHeight()/Const.half), getY()+(getHeight()/Const.half));
	}
	@Override
	public void update(Keyboard keyboard) {
		//Hur den rör sig
		if(keyboard.isKeyDown(Key.Left)) {
			if (getX() <= Const.wall) {
				setX(getX());	}
			else {
			setX(getX()-Const.racketspeed);	}
		}
		if(keyboard.isKeyDown(Key.Right)) {
			if(getX()+getWidth() >= Const.borderwidth+getHeight()) {
				setX(getX());	}
			else {
			setX(getX()+Const.racketspeed);	}
		}
	}
	//Kollar kollision
	@Override
	public boolean isCollision(Collidable ball) {

		return false;
	}
}
