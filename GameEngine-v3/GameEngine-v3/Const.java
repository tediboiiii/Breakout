
public class Const {
	
	public static String name;
	//Booleans
	public static boolean directionSide = true;
	public static boolean directionHeight = false;
	public static boolean pauseScreen = false;
	public static boolean timer = false; 
	public static boolean isRunning = true; 
	public static boolean hasSaved = false;
	
	//Boll
	public static final int bollsize=25;
	public static final int ballspeed =8;
	
	// Racket och lådor
	public static final int racketspeed =20;
	public static final int RowSpacing = 25;
	
	//Liv fontSize och andra saker
	public static final int frame = 1;
	public static final int  half = 2;
	public static final int ten =10;
	public static final int noll=0;
	public static final int number_of = 10;
	public static int liv =3;
	public static int score =0;
	public static int highscore = 0; 
	public static final int fontSize =40;
	public static final int FPS = 80;
	public static int countdown = 3; 
	public static int tickcount =0;
	
	//X och y Värden 
	public static final int life_posX= 25;
	public static final int life_posY = 25;
	public static final int ballY =300;
	public static final int ballX=50;
	public static final int rect_posY = 100;
	public static final int racketX = 400;
	public static final int racketY = 500;
	public static final int borderheight =600;
	public static final int wall =0;
	public static final int borderwidth= 800;
	public static final int Pause_posX= 150;
	public static final int pause_PosY= 450;
	public static final int congrats_posX =260;
	public static final int congrats_posY =240;
	public static final int win_posX =220;
	public static final int win_posY =340;
	public static final int countdownX = 400;
	public static final int countdownY = 300;
	public static final int Xdimension =100;
	public static final int Ydimension =600;
	public static final int Bluerect_posY =rect_posY -RowSpacing;
	public static final int Greenrect_posY =rect_posY;
	public static final int Redrect_posY =Bluerect_posY -RowSpacing;
	public static final int rect_posX =80;
	public static final int score_posY = life_posY;
	public static final int score_posX = 700;
	
	//Width och height
	public static final int rectheight =20;
	public static final int rectwidth =(borderwidth -100) /number_of;
	public static final int racketwidth =100;
	public static final int racketheight =20;
}
