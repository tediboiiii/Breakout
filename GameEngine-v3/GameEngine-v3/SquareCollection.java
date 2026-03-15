import java.awt.Color;
import java.awt.Graphics2D;
import java.util.*;
public class SquareCollection {
	// Skapar och hämtar lådorna med olika egenskaper
	private  ArrayList<RedBox> Rboxes = new ArrayList<>();
	private  ArrayList<BlueBox> Bboxes = new ArrayList<>();
	private  ArrayList<GreenBox> Gboxes = new ArrayList<>();
	
		public SquareCollection() {
		for(int i =Const.noll; i<Const.number_of; i++) {
			int setX = i*Const.rect_posX;

			RedBox Rbox = new RedBox(setX,Const.Redrect_posY, Const.rectwidth,Const.rectheight);
			BlueBox Bbox = new BlueBox(setX,Const.Bluerect_posY, Const.rectwidth,Const.rectheight);
			GreenBox Gbox = new GreenBox(setX,Const.Greenrect_posY, Const.rectwidth,Const.rectheight);

			Rboxes.add(Rbox);
			Gboxes.add(Gbox);
			Bboxes.add(Bbox);

		}
	}	// Ritar upp var låda för sig 
		public void draw(Graphics2D graphics) {
			for(RedBox R : Rboxes) {
				R.draw(graphics);	}
		for(BlueBox B : Bboxes) {
				B.draw(graphics);	}
		for(GreenBox G : Gboxes) {
				G.draw(graphics);	} 
		// Ritar score och liv medans spelet är igång
		graphics.setColor(Color.white);
		if(Const.isRunning ) {
		graphics.drawString("Score:"+ Const.score, Const.score_posX, Const.score_posY);}}
			
		
		public void update(Ball ball){
			// VArje loop kollar så att en låda försvinner när den blir träffad av boolen 
		    for (int i = 0; i < Rboxes.size(); i++) {
		        RedBox r = Rboxes.get(i);
		        if (r.isCollision(ball)) {
		            Bboxes.add(new BlueBox(r.getX(), r.getY(), r.getWidth(), r.getHeight()));
		            Rboxes.remove(i);
		            i--;
		            Const.score+=30;
		            return; 
		        }	}
			for(int i = 0; i<Bboxes.size(); i++) {
				BlueBox b = Bboxes.get(i);
				if(Bboxes.get(i).isCollision(ball)) {
					Gboxes.add(new GreenBox(b.getX(),b.getY(),b.getWidth(),b.getHeight()));
					Bboxes.remove(i);
					i--;
					Const.score+=20;
					return;
				}
				}
			
			for(int i =0; i <Gboxes.size(); i++) {
				if(Gboxes.get(i).isCollision(ball)) {
					Gboxes.remove(i);
					i--;
					Const.score +=10;
					return;
					}
				}
		Const.highscore = Const.score;
	}
		//Om det intef inns några lådor så returnerar den det
		public boolean Empty() {
			return Rboxes.isEmpty()&&Bboxes.isEmpty()&&Gboxes.isEmpty();
					
		}
		
}
