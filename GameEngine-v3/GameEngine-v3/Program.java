import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BorderLayout;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class Program extends JFrame  {
	GameBoard board;
	latest leftPanel;
	highest rightPanel;
	
	//Lägger till och skapr panelerna till programmet
	public Program() {
		rightPanel = new highest();
		leftPanel = new latest();
		
		board = new GameBoard();
		setLayout(new BorderLayout());
		add(board, BorderLayout.CENTER);

		add(rightPanel, BorderLayout.WEST);
		add(leftPanel,BorderLayout.EAST);

		setResizable(true);
		pack();
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
		board.start();

	}

	
	@Override
	protected void processKeyEvent(KeyEvent e) {
		super.processKeyEvent(e);
		board.processKeyEvent(e);
	}

	public static void main(String[] args) {
		Program program = new Program();
	}

}
