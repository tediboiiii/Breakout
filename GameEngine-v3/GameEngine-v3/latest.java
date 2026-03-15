import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class latest extends JPanel {
	//skapar DLM och Arraylist
	private static DefaultListModel<String> listModel = new DefaultListModel<>();
	private static ArrayList<String> list = new ArrayList<>();
	public latest() {
		loadFromFile();
		//Gör panelen snygg
		this.setBackground(Color.black);
		this.setLayout(new GridLayout(3,2));
		this.setPreferredSize(new Dimension(Const.Xdimension,Const.Ydimension));
		//skapar ne label och gör den snygg
		JLabel LatestLabel = new JLabel("LATEST RUNS");
		LatestLabel.setForeground(Color.YELLOW);
		LatestLabel.setBackground(Color.BLACK);
		//Skapar list<n och gör den snygg
		JList<String> jList = new JList<>(listModel);
		jList.setOpaque(true);
		jList.setBackground(Color.black);
		jList.setForeground(Color.yellow); 
		jList.setFocusable(false); 
		//lägger till allt i panelen 
		this.add(LatestLabel, BorderLayout.CENTER);
		this.add(jList, BorderLayout.CENTER);	}


	//tar emot namn och score från game och sparar det i listan 
	public static void saveLatest( int score) {
		//Sparar objekten i listan 
		list.add(0, "" + score); 
		// om listan är länmgre än tre tas det senaste objektet bort
		if(list.size()> 3) {
			list.remove(3);	}
		//rensar listan och ritar upp allt igen med siffror
		listModel.clear();
		for (int i = 0; i < list.size(); i++) {
			listModel.addElement((i + 1) + ": " + list.get(i));	}
		//spara listna i en annan fil
		saveToFile();		}


	//sparar listan i en annan fil så att jag kan hämta dne även när spelet stängs.
	public static void saveToFile() {
		//skapar en fil som går igenom varje rad och spar det i den nya txt filen
		try (PrintWriter out = new PrintWriter(new FileWriter("latest_saves.txt"));){
			for(int i=0; i<listModel.size(); i++)
				out.println(listModel.get(i));	}
		//om det blir error så skriver den ut det
		catch(IOException e){
			System.out.println("Error in latest savings");
			e.printStackTrace();	}	}


	//hämtar gammla resultat från filen
	private void loadFromFile(){
		File fil = new File("latest_saves.txt"); 
		//om den inte existerar händer inget
		if(!fil.exists()) return;
		//skappar en scanner som läser av nästa rad från filen och lägger till den i Jlist
		try(Scanner scanner = new Scanner(fil)){
			listModel.clear();
			list.clear();
			
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				listModel.addElement(line);
				
				//Tar bort i: i listan som fanns i förra resultatet från förra filen 
				if(line.contains(": ")) {
					String ScoreOnly= line.substring(line.indexOf(": ") +2);
					list.add(ScoreOnly);	}
				//lägger till i listan så att inte det overrridas varje gång ett nytt resultat fråne tt nytt fönster kommer upp
				else {list.add(line);	}	}
			
			//error hantering
		} catch (FileNotFoundException e) {
			e.printStackTrace();	}	}	}
