import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class highest  extends JPanel{
	//listorna
	private static ArrayList<entry> items = new ArrayList<>();
	private static DefaultListModel<String> listModel = new DefaultListModel<>();

	public highest() {
		readFile();
		//panel label och jlist utseende
		this.setBackground(Color.black);
		this.setLayout(new GridLayout(3,2));
		this.setPreferredSize(new Dimension(Const.Xdimension,Const.Ydimension));
		JLabel LatestLabel = new JLabel("TOP 10");
		LatestLabel.setForeground(Color.YELLOW);
		LatestLabel.setBackground(Color.BLACK);
		JList<String> jList = new JList<>(listModel);
		jList.setOpaque(true);
		jList.setBackground(Color.black);
		jList.setForeground(Color.yellow); 
		jList.setFocusable(false); 
		//lägger till i panelen 
		this.add(LatestLabel, BorderLayout.CENTER);
		this.add(jList, BorderLayout.WEST);		}
	
	//sparar namn och score 
	public static void	saveHighest (String name, int score) {
		//lägger till i listan 
		items.add(new entry(name, score));
		//sorterar score i listan kollar vilken som är störst och returnerar svaret
		Collections.sort(items,(a,b) -> b.score-a.score);
		//skriver bara ut dom 10 högsta
		if(items.size() > 10) {
			items.remove(10);	}
		//updatera listan 
		updateListModel();
		savetoFile();	}
	
	
	// Hantera DLM visuellt 
	private static void updateListModel() {
		listModel.clear();
		for(int i =0; i<items.size(); i++) {
			entry e = items.get(i);
			listModel.addElement((i+1)+ ": " + e.name + ":  " + e.score);	}}
	
	
	//hanterar entry istället för string så man kan sortera
	private static class entry {
		String name;
		int score;
		entry(String n, int s) {this.name =n; this.score = s; }	}
	
	
	//fil hantering 1. spara i filen 
	private static void savetoFile() {
		//skapar en fil som går igenom varje rad och spar det i den nya txt filen
		try (PrintWriter out = new PrintWriter(new FileWriter("highScore_saves.txt"));){
			for(entry e : items)
				out.println(e.name+ ":" +e.score);
		}
		//om det blir error så skriver den ut det
		catch(IOException e){
			System.out.println("Error in latest savings");
			e.printStackTrace();	}	}
	
	
	
	//filhantering 2. läs av filemn
	private static void readFile() {
		File fil = new File("highScore_saves.txt"); 
		//om den inte existerar händer inget
		if(!fil.exists()) return;
		
			//skapar en scanner som läser av nästa rad från filen och lägger till den i Jlist
			try(Scanner scanner = new Scanner(fil)){
				listModel.clear();
				items.clear();
				
				//loopar igenom varje rad i filen
				while(scanner.hasNextLine()) {
					String line = scanner.nextLine();
					
					//delar upp och lägger till  varje del  för sig själv
					String[] parts = line.split(":");
					
					//Sparar dom olika delarna namn som en string och score som en int
					String name = parts[0].trim();
					int score = Integer.parseInt(parts[1].trim());
					
 					items.add(new entry(name, score));		}
				//updaterar listan visuellt
					updateListModel();
					
				//error hantering
			} catch (FileNotFoundException e) {
				e.printStackTrace();	}	}	}
