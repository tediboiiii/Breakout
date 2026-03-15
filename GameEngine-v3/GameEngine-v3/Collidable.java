//Kollision hämtar värdena 
public interface Collidable {
	public boolean isCollision(Collidable otherObject);
	public int getX();
	public int getY();
	public int getWidth();
	public int getHeight();
}
