package bob;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

/**
 * A class which stores information about the creatures
 * 
 * @author F. Szubert
 */
class Creature implements Serializable
{
	char c[][];
	int hits[];
	int size;
	/**
	 * Initialises variables of the class to default values
	 * @param creature The shape of the creature as a 2d array of chars
	 */
	public Creature(char[][] creature)
	{
		this.c = creature;
		this.hits = new int[] {0, 0};
		this.size = countElements();
	}
	
	/**
	 * Counts how many parts of a creature there are
	 * @return n Number of parts of a creature
	 */
	public int countElements()
	{
		int n = 0;
		for(int i = 0; i < c.length; i++)
		{
			for(int j = 0; j < c[i].length; j++)
			{
				if(c[i][j] != ' ')
				{
					n++;
				}
			}
		}
		return n;
	}
}

/**
 * Stores information about the board
 * @author F. Szubert
 */
class board implements Serializable
{
	int m; // couldn't think of a name, if i come up with something i'll change it
	boolean found;

	/**
	 * Initialises variables to default
	 */
	public board()
	{
		this.m = 0;
		this.found = false;
	}
}

/**
 * Stores all of the game logic and variables relating to the game
 * @author F. Szubert
 */
public class Game
{

	private board[][] board1; //declaring the boards for 2 players
	private board[][] board2;

	private Player p1; //declaring 2 Player objects
	private Player p2;

	private int turn; //declaring the turn variable used for deciding which player is playing

	private int creatureIndex;//unique identifier for creatures
	
	private String path; // path the the directory where save/load files are
	private int board_size_x; // size of the board
	private int board_size_y; // size of the board
	//stores the shape of the creatures which are then passed to an object of type Creature
	char creatures3d[][][] = { { { 'c' } }, // c1
			{ { 's', 's', 's' } }, // c2 },
			{ { 'v', ' ', ' ', ' ', 'v' }, // c3
					{ ' ', 'v', ' ', 'v', ' ' }, { ' ', ' ', 'v', ' ', ' ' } },
			{ { ' ', ' ', 'a', ' ', ' ' }, // c4
					{ ' ', 'a', ' ', 'a', ' ' }, { 'a', ' ', ' ', ' ', 'a' }, { ' ', 'a', ' ', 'a', ' ' },
					{ ' ', ' ', 'a', ' ', ' ' } },
			{ { 'l', ' ', ' ' }, { 'l', ' ', ' ' }, { 'l', ' ', ' ' }, { 'l', 'l', 'l' },//c5
						}

	};

	int[] creatureType;// stores which creatures are to be placed
	char[] creatureChars;// stores the characters used to represent the creatures
	private Creature[] creatures;//declares an array of Creature objects

	/**
	 * Game Constructor, initialises variables
	 */
	public Game()
	{
		board_size_x = 10;//sets board size
		board_size_y = 10;
		
		board1 = new board[board_size_x][board_size_y];//declaring the boards with a size
		board2 = new board[board_size_x][board_size_y];
		p1 = new Player("Bob");//initialises players
		p2 = new Player("Evil Bob");
		creatureType = new int[] { 0, 0, 1, 2, 3, 4};// and so on
		creatureChars = new char[] {'c', 's', 'v', 'a', 'l'};
		creatureIndex = 0;
		path = "C:\\Users\\Franek\\Documents\\Computer Science - Year 1\\CS12002 Software\\AssessmentB_savedGames\\";
	}

	/**
	 * Decides which player starts,
	 * initialises boards and sets up the creatures on the board
	 * creatures are placed randomly
	 */
	public void startGame()
	{
		turn = (int) (Math.random() * 2); // generates a random number between 0 and 1 to decide whose turn it is
		System.out.println("Turn: " + turn);
		initialiseBoards();

		clearScreen();
		setCreatures();
		randomPlacement(board1);
		creatureIndex = 0;
		randomPlacement(board2);
		
	}

	/*
	 * All of the get and set methods are here only because of me trying
	 * to add the GUI
	 */
	
	
	/**
	 * returns the size of the board in the X direction
	 * @return board_size_x
	 */
	public int getSizeX()
	{
		return board_size_x;
	}
	/**
	 * returns the size of the board in the Y direction
	 * @return board_size_y
	 */
	public int getSizeY()
	{
		return board_size_y;
	}
	/**
	 * returns 1 board or the other depending on whose turn it is
	 * @return board1 if turn = 0, board2 if turn = 1
	 * 
	 */
	public board[][] getBoard()
	{
		if(turn == 0)
		{
			return board1;
		}
		else
		{
			return board2;
		}
	}
	/**
	 * returns 1 player or the other depending on whose turn it is
	 * @return p1 if turn = 0, p2 if turn = 1
	 */
	public Player getPlayer()
	{
		if(turn == 0)
		{
			return p1;
		}
		else
		{
			return p2;
		}
	}
	/**
	 * Overloaded getPlayer because why not.
	 * It is used in the GUI class
	 * @param turn
	 * @return p1 if turn = 0, p2 if turn = 1
	 */
	public Player getPlayer(int turn)
	{
		if(turn == 0)
		{
			return p1;
		}
		else
		{
			return p2;
		}
	}
	
	/**
	 * returns the current turn
	 * @return turn
	 */
	public int getTurn()
	{
		return this.turn;
	}
	/**
	 * Runs the Creature constructor which
	 * initialises the char[][] c in a Creature object creatures
	 */
	public void setCreatures()
	{
		creatures = new Creature[creatureType.length];
		for(int i = 0; i < creatureType.length; i++)
		{
			creatures[i] = new Creature(creatures3d[creatureType[i]]);
		}
	}
	
	/**
	 * returns the path to the save/load folder
	 * @return path
	 */
	public String getPath()
	{
		return path;
	}
	
	/**
	 * Used to set the Players names
	 */
	public void setPlayersName()
	{
		Scanner key = new Scanner(System.in);

		System.out.println("Player 1, Please enter your name");
		p1.setName(key.nextLine());
		System.out.println("Player 2, Please enter your name");
		p2.setName(key.nextLine());
	}

	/**
	 * initialises the board because otherwise you get,
	 * this object is null errors
	 */
	public void initialiseBoards()
	{
		for (int i = 0; i < board1.length; i++)
		{
			for (int j = 0; j < board1[0].length; j++)
			{
				board1[i][j] = new board();
				board2[i][j] = new board();
			}
		}
	}

	/**
	 * With the GUI added the menu does almost nothing
	 * but without it,
	 * it checked if the game was won by either player, if so goes back to the main class
	 * 
	 * It also asked the user for input,
	 * 1 for entering coordinates
	 * 2 for saving
	 * 3 for exiting
	 * 
	 * @return game
	 */
	public boolean menu()
	{
		
		boolean game = true;
		if (turn == 0)
		{
			game = checkIfWon(p2) ? false : true;
			System.out.println("Game1 " + game);
		}
		else
		{
			game = checkIfWon(p1) ? false : true;
			System.out.println("Game2 " + game);
		}
		if(!game)
		{
			return game;
		}
		//This was here for the console version
//		Scanner key = new Scanner(System.in);
//		System.out.println("Please choose one of the following options ");
//		System.out.println("1. Enter coordinates\n2. Save the game\n3. Quit game");
//		int option = key.nextInt();
//		key.nextLine();
//		while (option < 1 || option > 3)
//		{
//			System.out.println("Error! Please enter a valid option ");
//			System.out.println("Please choose one of the following options ");
//			System.out.println("1. Enter coordinates\n2. Save the game\n3. Quit game");
//			option = key.nextInt();
//			key.nextLine();
//		}
//
//		
//		switch (option)
//		{
//			case 1:
//				if (turn == 0)
//				{
//					takeTurn(p1, board1);
//				}
//				else
//				{
//					takeTurn(p2, board2);
//				}
//				break;
//			case 2:
//				saveGame();
//				break;
//			case 3:
//				game = false;
//				break;
//		}
		return game;
	}

	/**
	 * method where user inputs the coordinates, they are checked, and board is displayed again
	 * and without GUI it also switched the turns using the next method
	 * @param p, current player
	 * @param board, current board
	 */
	public void takeTurn(Player p, board[][] board)
	{

		p.displayDetails();
		displayBoard(board);

		int r = getRow(board) - 1;
		int c = getCol(board) - 1;

		while (board[r][c].found == true)
		{
			System.out.println("This coordinate has already been searched.\nPlease choose again ");
			r = getRow(board) - 1;
			c = getCol(board) - 1;
		}

		checkHit(r, c, board, p);
		
		clearScreen();
		
		p.displayDetails();
		displayBoard(board);

		
		
	}

	/**
	 * switches turn between 1 and 0 depending on current value
	 */
	public void switchTurn()
	{
		if (turn == 0)
		{
			turn = 1;
		}
		else
		{
			turn = 0;
		}
	}
	/**
	 * Checks if current player has more than or exactly 80 points
	 * or whatever value was set
	 * returns true if true, else false
	 * @param p Current player
	 * @return true, false
	 */
	public boolean checkIfWon(Player p)
	{
		int pointsToWin = 80;
		if(p.getPoints() >= pointsToWin)
		{
			System.out.println("Congratulations!\nYou get a score above " + pointsToWin);
			System.out.println("Player : " + p.getName() + " wins with a score " + p.getPoints());
			return true;
		}
		return false;
	}
	/**
	 * checks if the coordinate entered is a hit.
	 * first it checks if the coordinates are empty, if yes then the player missed, element is set to found.
	 * if not, points are awarded to the player
	 * if the player has hit all possible elements of a creature they get additional points
	 * element is set to found
	 * @param r, row entered by player
	 * @param c, column entered by player
	 * @param board, current board
	 * @param p, current player
	 */
	public void checkHit(int r, int c, board[][] board, Player p)
	{
		if (board[r][c].m != 0)
		{
			System.out.println("Creature found ");
			board[r][c].found = true;
			p.changePoints(5);
			creatures[board[r][c].m - 1].hits[getTurn()]++;
			if(creatures[board[r][c].m - 1].hits[turn] >= creatures[board[r][c].m - 1].size)
			{
				p.changePoints(5);
			}
		}
		else
		{
			System.out.println("Miss");
			board[r][c].found = true;
		}
	}
	/**
	 * Gets and validates user input for the column they want to search
	 * @param board, current board, because I made this before adding the board_size variables
	 * @return c, column
	 */
	int getCol(board[][] board)
	{
		Scanner key = new Scanner(System.in);

		System.out.println("Please enter the column of the coordinate you want to search: ");
		int c = inputInt();
//		key.nextLine();
		while (c < 1 || c > board[0].length)
		{
			System.out.println("Error! The column you entered is out of bounds\n"
					+ "Please enter a column between 0 and " + board[0].length);
			c = inputInt();
//			key.nextLine();
		}
		return c;
	}
	/**
	 * Gets and validates user input for the row they want to search
	 * @param board, current board, because I made this before adding the board_size variables
	 * @return r, row
	 */
	int getRow(board[][] board)
	{
		Scanner key = new Scanner(System.in);

		System.out.println("Please enter the row of the coordinate you want to search: ");
		int r = inputInt();
//		key.nextLine();
		while (r < 1 || r > board.length)
		{
			System.out.println("Error! The row you entered is out of bounds\n" + "Please enter a row between 0 and "
					+ board.length);
			r = inputInt();
//			key.nextLine();
		}
		return r;
	}

	/**
	 * Checks if the area where a creature is about to be placed
	 * is already taken
	 * Because of the way I did this, creatures can 'overlap'
	 * for example: there can be another creature inside the anemone creature assuming it fits
	 * @param r, row
	 * @param c, column
	 * @param index, indicates which creature is going to be placed
	 * @param creature, creature object
	 * @param board, current board
	 * @return false if not able to place next creature, otherwise true
	 */
	public boolean checkArea(int r, int c, int index, Creature[] creature, board[][] board)
	{
		for (int i = r; i < creature[index].c.length + r; i++)
		{
			for (int j = c; j < creature[index].c[0].length + c; j++)
			{
				if (board[i][j].m != 0 && creature[index].c[i-r][j-c] != ' ')
				{
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * Generates random row and column,
	 * loops through all creatures set in the creatureType array
	 * tries to place a creature at specified row and column
	 * if not possible generates new random row and column
	 * @param board, current board	
	 */
	public void randomPlacement(board[][] board)
	{
		creatureIndex = 0;
		int row = (int) (Math.random() * board.length);
		int col = (int) (Math.random() * board[0].length);

		for (int i = 0; i < creatures.length; i++)
		{
			while (!placeCreature(row, col, i, creatures, board))
			{
				row = (int) (Math.random() * board.length);
				col = (int) (Math.random() * board[0].length);
			}
		}
	}

	/**
	 * First checks if the creature to be placed will be in bounds
	 * calls the checkArea function to make sure it's clear to be placed
	 * Places the creature
	 * increments creatureIndex
	 * @param r, row
	 * @param c, column
	 * @param index, specifies which creature will be placed
	 * @param creature, creature object 
	 * @param board, current board
	 * @return false if unsuccessful, true otherwise
	 */
	public boolean placeCreature(int r, int c, int index, Creature[] creature, board[][] board)
	{
		if (!(r < 0 || (r + creature[index].c.length) > board.length)
				&& !(c < 0 || (c + creature[index].c[0].length) > board[0].length))
		{
			if (checkArea(r, c, index, creature, board))
			{
				for (int i = 0; i < creature[index].c.length; i++)
				{
					for (int j = 0; j < creature[index].c[i].length; j++)
					{
						if(creature[index].c[i][j] != ' ')
						{
							board[i + r][j + c].m = creatureIndex+1;
						}
					}
				}
			}
			else
			{
				return false;
			}
		}
		else
		{
			return false;
		}
		creatureIndex++;
		return true;
	}

	/**
	 * displays the board 
	 * @param board, current board
	 */
	public void displayBoard(board[][] board)
	{
		System.out.print("   ");
		for (int i = 0; i < board.length; i++)
		{
			System.out.printf("%-3s", (i + 1));
		}
		System.out.println();
		for (int i = 0; i < board.length; i++)
		{
			System.out.printf("%-3s", (i + 1));
			for (int j = 0; j < board[0].length; j++)
			{
				if (board[i][j].found || !board[i][j].found)
				{
					if (board[i][j].m != 0)
					{
						System.out.printf("%-3s", creatureChars[creatureType[board[i][j].m-1]] + " ");
					}
					else
					{
						System.out.printf("%-3s", "!");
					}
				}
				else
				{
					System.out.printf("%-3s", "-");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

	/**
	 * sets the path for the loadGame method
	 * I used File instead of string because i thought I might do more with it
	 * but ended up not bothering much.
	 * 
	 * If there are no files to load from the user will get stuck in an infinite loop
	 * I can't be bothered fixing it. 
	 * @return File f
	 */
	public File setLoadFile()
	{
		Scanner key = new Scanner(System.in);
		File f = new File(path);
		String[] files = f.list();
		for(int i = 0; i < files.length; i++)
		{
			System.out.println(files[i]);
		}
		System.out.println("Please enter the name of the save file you want to load ");
		String fileName = key.nextLine();
		f = new File(path + fileName);
		System.out.println("File: " + f.getPath());
		
		while (!f.isFile())
		{
			System.out.println("That save file doesn't exist please choose another");
			fileName = key.nextLine();
			f = new File(path + fileName);
		}
		
		return f;
	}
	
	/**
	 * same as setLoadFile
	 * sets the path for the saveGame method
	 * I used File instead of string because i thought I might do more with it
	 * but ended up not bothering much.
	 * @return File f
	 */
	public File setSaveFile()
	{
		Scanner key = new Scanner(System.in);
		File f = new File(path);
		String[] files = f.list();
		for(int i = 0; i < files.length; i++)
		{
			System.out.println(files[i]);
		}
		System.out.println("Please name this save file ");
		String fileName = key.nextLine();
		f = new File(path + fileName);
		System.out.println("File: " + f.getPath());
		
		while (f.isFile())
		{
			System.out.println("That save name already exists, please choose another");
			fileName = key.nextLine();
			f = new File(path + fileName);
		}
		
		return f;
	}
	
	/**
	 * Loads a save file, back into the correct objects from the ArrayList
	 * @param f, file to load from
	 */
	public void loadGame(File f)
	{
		initialiseBoards();
		FileInputStream file;
		ObjectInputStream in;
		try
		{
			file = new FileInputStream(f.getPath());
			in = new ObjectInputStream(file);
			ArrayList<Object> loadedState = (ArrayList<Object>) in.readObject();

			board1 = (board[][]) loadedState.get(0);
			board2 = (board[][]) loadedState.get(1);
			p1 = (Player) loadedState.get(2);
			p2 = (Player) loadedState.get(3);
			turn = (Integer) loadedState.get(4);
			creatures = (Creature[]) loadedState.get(5);
			in.close();
			file.close();
		} catch (IOException e)
		{
			System.out.println("Error: " + e);
		} catch (ClassNotFoundException e)
		{
			System.out.println("Error: " + e);
		}

	}
	/**
	 * puts all needed objects and variables into an ArrayList of objects
	 * saves it to a file
	 * @param f, file to save to 
	 */
	public void saveGame(File f)
	{// I used stackoverflow for most of the code for both this method and the
		// loadGame method.
		// I used chatGPT to explain the code found on stackoverflow.
		// used the documentation to change the code from a hashmap to an arrayList
		// stackoverflow link:
		// https://stackoverflow.com/questions/38885245/serialize-multiple-different-objects-single-in-java
		ArrayList<Object> gameState = new ArrayList<>();
		gameState.add(board1);
		gameState.add(board2);
		gameState.add(p1);
		gameState.add(p2);
		gameState.add(turn);
		gameState.add(creatures);
		
		

		FileOutputStream file;
		ObjectOutputStream out;
		
		try
		{
			file = new FileOutputStream(f.getPath());
			out = new ObjectOutputStream(file);
			out.writeObject(gameState);
			out.close();
			file.close();
		} catch (IOException e)
		{
			System.out.print("Error: " + e);
		}
	}

	public static void clearScreen()
	{
		System.out.print("\033[H\033[2J");
		System.out.flush();
	}
	
	public int inputInt()
	{
		Scanner key = new Scanner(System.in);
		while (!key.hasNextInt())
		{
			System.out.println("Please input an integer ");
			key.next();
		}
		return key.nextInt();
	}
}
