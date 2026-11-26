package bob;

import java.util.Scanner;

import javax.swing.SwingUtilities;

/**
 * class which starts the rest of the program
 * @author F. Szubert
 */
public class Main
{
	Game g; //declaring a game object
	private boolean game = true;

	/**
	 * declares on object of the main class and runs the run() method
	 */
	public static void main(String[] args)
	{
		Main app = new Main();
		app.run(); 
	}

	/**
	 * gets user input for an option
	 * play with the gui or exit
	 * if user selects the play option, the g, and gui object is initialised 
	 */
	void run()
	{
		g = new Game();
		Scanner key = new Scanner(System.in);
		System.out.println("Would you like to:\n1. play using the GUI\n2. Or Exit");
		int option = g.inputInt();
//		key.nextLine();
		while (option < 1 || option > 2)
		{
			System.out.println("Error! Please enter a number between 1 and 2.\nWould you like to:\n1. play using the GUI\n2. Or Exit");
			option = g.inputInt();
//			key.nextLine();
		}
		
		if(option == 1)
		{
			g = new Game();
			GUI gui = new GUI(g);
			
			//not sure what this does but stackoverflow said to do this 
			//because some .awt methods aren't thread safe, like the JOptionPane which I'm using
			SwingUtilities.invokeLater(() -> 
			{
				GUI.createAndShowGUI(g);
				
			});
		}
		else
		{
			System.out.println("Thank you for playing the game. ");
			System.exit(0);
		}
	}
	
	/**
	 * Used to start the console version of the game
	 * now does nothing.
	 */
	void menu()
	{
		Scanner key = new Scanner(System.in);
		game = true;
		System.out.println("Please choose one of the following options");
		System.out.println("1. Start new game\n2. Load a previously saved game\n3. View Help\n4. Exit");
		int option = g.inputInt();
		key.nextLine();

		switch (option)
		{
			case 1:
				g = new Game();
				g.startGame();
				
//				g.setPlayersName();
				while (game)
				{
					game = g.menu();
				}
				break;
			case 2:
				g = new Game();
				g.startGame();
				g.loadGame(g.setLoadFile());
				
				while (game)
				{
					game = g.menu();
				}
				break;
			case 3:
				help();
				break;
			case 4:
				run();
				break;
		}
		menu();
	}

	/**
	 * Displays the rules of the game	
	 */
	void help()
	{
		System.out.println("");
	}
}
