import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

import javax.swing.JOptionPane;

public class Game {
	private SquareCollection boxes= new SquareCollection() ;
	private rectangle rectangle;
	private Ball ball;


	public Game(GameBoard board) {
		//skapar bollar och racket
		ball = new Ball(Const.ballX,Const.ballY,Const.bollsize,Const.bollsize);
		rectangle = new rectangle(Const.racketY,Const.racketX,Const.racketwidth,Const.racketheight);
	}

	public void update(Keyboard keyboard) {

		//Ritar upp medans spelet körs 
		if(Const.isRunning) {
			ball.update(keyboard);
			rectangle.update(keyboard);
			ball.isCollision(rectangle);
			boxes.update(ball);	}
		//Om det inte finns några lådor 
		if(boxes.Empty()) {
			Const.isRunning = false; 
		}
		//Pausa spelet
		if(keyboard.isKeyDown(Key.Escape)) {
			Const.pauseScreen= true;
			Const.isRunning = false ;
		}
		//Om man klickar space medans man har pausat så börjar en nedräknare 
		if(keyboard.isKeyDown(Key.Space) && Const.pauseScreen ) {
			Const.timer = true;
			Const.pauseScreen = false;
			Const.countdown = 3;
		}
		//Om man trycker Enter så kör den igen 
		if(keyboard.isKeyDown(Key.Enter) && Const.isRunning == false) {
			Const.pauseScreen =false;
			reset();
		}
		// Om spelet slutar så kör den nameBox och skickar resultaten till panelerna
		if(!Const.isRunning && !Const.pauseScreen && !Const.hasSaved) {
			nameBox(); 
			latest.saveLatest(Const.score);
			highest.saveHighest(Const.name, Const.score);
			Const.hasSaved = true;
		}
	}

	public void draw(Graphics2D graphics) {

		boxes.draw(graphics);
		ball.draw(graphics);
		rectangle.draw(graphics);
		//Ritar upp du vann eller du förlorade med score och allt
		if(Const.isRunning == false && Const.timer == false || Const.pauseScreen){
			Const.highscore =Const.score;
			graphics.setColor(Color.WHITE);
			graphics.setFont(new Font("Arial", Font.BOLD,Const.fontSize));
			graphics.drawString("YOUR SCORE: " + Const.score, Const.win_posX, Const.win_posY);

			if(Const.liv ==0 && Const.pauseScreen == false) {
				graphics.drawString("GAME OVER", Const.congrats_posX, Const.congrats_posY);
				graphics.drawString("Press enter to try again ", Const.Pause_posX ,Const.pause_PosY);	
			}

			else if(Const.liv != 0 && Const.pauseScreen ==false) {
				graphics.drawString("YOU WON", Const.congrats_posX, Const.congrats_posY);
				graphics.drawString("Press enter to try again ",Const.Pause_posX ,Const.pause_PosY );
			}
		}
		//kör en pause funkition
		if(Const.pauseScreen && Const.liv != 0) {
			pause(graphics);
		}
		//kör timer
		if(Const.timer) {
			Const.tickcount ++;
			timer(graphics);
		}}

	//Pause screen
	private void pause(Graphics2D graphics) {
		graphics.setColor(Color.WHITE);
		graphics.setFont(new Font("Arial", Font.BOLD,Const.fontSize));
		graphics.drawString("PAUSE", Const.congrats_posX, Const.congrats_posY);
		graphics.drawString("Press Space to Continue",Const.Pause_posX ,Const.pause_PosY);}

	//nedräknare
	private void timer(Graphics2D graphics) {
		if(Const.tickcount >= Const.FPS) {
			Const.countdown --;
			Const.tickcount =0;
		}
		if(Const.countdown <=0) {
			Const.isRunning = true;
			Const.timer = false;
		}
		graphics.setColor(Color.WHITE);
		graphics.setFont(new Font("Arial", Font.BOLD,Const.tickcount));
		graphics.drawString(""+Const.countdown, Const.countdownX, Const.countdownY);
	}

	// reset om man vill köra igen 
	private void reset() {
		boxes=  new SquareCollection() ;
		ball = new Ball(Const.ballX,Const.ballY,Const.bollsize,Const.bollsize);
		rectangle = new rectangle(Const.racketY,Const.racketX,Const.racketwidth,Const.racketheight);
		Const.score =0;
		Const.liv =3;
		Const.countdown =3;
		boxes.update(ball);
		Const.hasSaved =false;
		Const.isRunning =true;
	}

	//Visar en namebox som sparar ditt namn 
	private void nameBox() {
		Const.isRunning = false;
		String name = JOptionPane.showInputDialog("Enter your name (max 3 characters)");
		if(name == null) {return;}
		else if(name == "") {name = "alt";}
		else if(name.length() >3) { nameBox();}
		else { Const.name =name; Const.name =name.toUpperCase();}
	}

}


