package bob;

/**
 * SampleGUI: 
 * 
 * @author Iain Martin 
 * @version 1.0
 * 
 * Notes to use ConnectGui
 *  ConnectGuu is intended as a replacement for a Menu class for the 
 *  Connect4 project.
 *  This is optional and would be given credit as an optional extra if
 *  you make a good job of using and adapting it.
 *  However, please feel free to implement your own GUI in any way you wish
 *  to. This intention of this example is not to restrict you in any way
 *  but to give you a head-start if you wish to play with GUI code and
 *  are not sure how to get started.
 *  
 *  Comments that start with ConnectGUI mark where you might 
 *  add your own code. Please do not attempt to use this GUI until
 *  you have already met the minimum requirements of the project.
 * 
 * Notes:
 *  Event handlers have been set up for Menu Options
 *  NewGame, LoadGame and Save Game.
 *  
 *  An Event handler has also been set up for a Mouse Click on
 *  the grid which calls clickSquare(row, col), setting it to a specific
 *  colour.
 *  
 *  To add functionality to this GUI add you code to these functions
 *  which are at the end of this file. 
 *  
 *  Potential additions: FileChoosers could be implemented and the grid characters
 *  could be replaced with graphics by loading gifs or jpgs into the grid which is
 *  created from JButtons.
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.nio.file.Path;

// To make it clear I don't know what a lot of this code does
// It was mostly found on random web sites, the official documentation, and stackOverflow

/**
 * class which contains all the code for playing the game with a gui
 * 
 */
public class GUI implements ActionListener
{
	private Game game;

	/**
	 * constructor, Initialises variables
	 * @param g
	 */
	public GUI(Game g)
	{
		this.game = g;
		game.startGame();
		GRID_SIZE_X = game.getSizeX();
		GRID_SIZE_Y = game.getSizeY();
		game.displayBoard(game.getBoard());
	}


	// Default filename to use for saving and loading files
	// Possible improvement: replace with a FileChooser
	private final static String DEFAULT_FILENAME = "KnockoffBattleships.txt";
	private int GRID_SIZE_X, GRID_SIZE_Y;
	private JButton[][] buttonArray;
	int count = 0;
	static JFrame frame;
	JLabel label;

	/**
	 * Creates the top bar of the gui.
	 * It has the menu where the user is able to:
	 * 	start a new game
	 * 	save
	 * 	load
	 * 	exit
	 * an End Turn button
	 * and information about the current player
	 * @return
	 */
	public JMenuBar createMenu()
	{
		JMenuBar menuBar = new JMenuBar();
		;
		JMenu menu = new JMenu("Project Nova Menu");
		JMenuItem menuItem;

		menuBar.add(menu);

		JButton endTurn = new JButton("End Turn");
		endTurn.addActionListener(this);
		menuBar.add(endTurn);
		
		// A group of JMenuItems. You can create other menu items here if desired
		menuItem = new JMenuItem("New Game");
		menuItem.addActionListener(this);
		menu.add(menuItem);


		menuItem = new JMenuItem("Save Game");
		menuItem.addActionListener(this);
		menu.add(menuItem);

		menuItem = new JMenuItem("Load Game");
		menuItem.addActionListener(this);
		menu.add(menuItem);
		
		menuItem = new JMenuItem("Exit");
		menuItem.addActionListener(this);
		menu.add(menuItem);
		
		label = new JLabel();
		menuBar.add(Box.createHorizontalGlue()); // pushes label to the right
	    menuBar.add(label);
	    
		// a submenu
		menu.addSeparator();
		return menuBar;
		}

	/**
	 * Creates(?) the 2d array of buttons used for the board
	 * @return
	 */
	public Container createContentPane()
	{
		
		JPanel grid = new JPanel(new GridLayout(GRID_SIZE_Y, GRID_SIZE_X));
		buttonArray = new JButton[GRID_SIZE_Y][GRID_SIZE_X];

		for (int i = 0; i < buttonArray.length; i++)
		{
			for(int j = 0; j < buttonArray[0].length; j++)
			{
				buttonArray[i][j] = new JButton(" ");
				// This label is used to identify which button was clicked in the action
				// listener
				buttonArray[i][j].setActionCommand(i+","+j); // String "0", "1" etc.
				buttonArray[i][j].addActionListener(this);
				grid.add(buttonArray[i][j]);
			}
		}
		return grid;
	}

	/**
	 * This method handles events from the Menu and the board.
	 *
	 */
	public void actionPerformed(ActionEvent e)
	{
		
		String classname = getClassName(e.getSource());
		JComponent component = (JComponent) (e.getSource());
		
		if (classname.equals("JMenuItem"))
		{
			JMenuItem menusource = (JMenuItem) (e.getSource());
			String menutext = menusource.getText();

			// Determine which menu option was chosen
			
			if (menutext.equals("Save Game"))
			{
				/* ConnectGUI Add your code here to handle Save Game **********/
				SaveGame();
			}
			else if (menutext.equals("Load Game"))
			{
				LoadGame();
			}
			else if (menutext.equals("New Game"))
			{
				/* ConnectGUI Add your code here to handle Save Game **********/
				NewGame();
			}
			else if(menutext.equals("Exit"))
			{
				frame.dispose();
				Main app = new Main();
				app.run();
			}
			
		}
		// Handle the event from the user clicking on a command button
		else if (classname.equals("JButton"))
		{
			//maybe should have done this as a method but it is just 1 line
			label.setText("Turn = Player " + (game.getTurn()+1) + ", Name = " + game.getPlayer().getName() + ", Score = " + game.getPlayer().getPoints());

			JButton button = (JButton) (e.getSource());
			String bnum = (button.getActionCommand());//not sure what this does 
			if(bnum.equals("End Turn")) //checks if the button clicked is the End Turn button
			{
				//if it is, the boar is cleaned, turn is switched, other players board displayed 
				//and the information about the new player is displayed
				cleanBoard();
				game.switchTurn();
				updateBoard();
				count =0;
				game.displayBoard(game.getBoard());
				label.setText("Turn = Player " + (game.getTurn()+1) + ", Name = " + game.getPlayer().getName() + ", Score = " + game.getPlayer().getPoints());

			}
			else
			{
				if(count >= 1)
				{//if the user tries to click more than 1 square in 1 turn
					System.out.println("You can't click 2 buttons on 1 turn, Please end your turn");
					JOptionPane.showMessageDialog(frame, "You can't click 2 buttons on 1 turn, Please end your turn");
					
				}
				else
				{
					int row = Integer.parseInt(bnum.split(",")[0]);
					int col = Integer.parseInt(bnum.split(",")[1]);
					//gets the row and column from the buttons
					
					/*
					 * ConnectGUI Add your code here to handle user clicking on the grid
					 ***********/
					if(game.getBoard()[row][col].found)//if the user has searched this element before
					{// display 'error'
						System.out.println("This element has already been searched, Please choose again");
						JOptionPane.showMessageDialog(frame, "This element has already been searched, Please choose again");
					}
					else
					{
						//otherwise, increment count
						count++;
						clickSquare(row, col);//checks what square has been hit
						// and updates information on the board, and things like points
						
						if(game.checkIfWon(game.getPlayer()))
						{
							frame.dispose();
							Main app = new Main();
							app.run();
						}
					}
				}
			}
		}
	}
	

	/**
	 * Returns the class name
	 */
	protected String getClassName(Object o)
	{
		String classString = o.getClass().getName();
		int dotIndex = classString.lastIndexOf(".");
		return classString.substring(dotIndex + 1);
	}

	/**
	 * Create the GUI and show it. For thread safety, this method should be invoked
	 * from the event-dispatching thread.
	 * 
	 * Also gets the name of the 2 players
	 */
	public static void createAndShowGUI(Game game)
	{
		// Create and set up the window.
		frame = new JFrame("Knockoff Battleships");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		// Create and set up the content pane.
		GUI Connectgui = new GUI(game);
		frame.setJMenuBar(Connectgui.createMenu());
		frame.setContentPane(Connectgui.createContentPane());

		
		// Display the window, setting the size
		frame.setSize(800, 600);
		frame.setVisible(true);
		
		String name = JOptionPane.showInputDialog(frame, "Player " + (1) + ", Enter your name: ");
		name = (name == null || name.length() == 0) ? "Bob" : name;
		game.getPlayer(0).setName(name); 
		
		name = JOptionPane.showInputDialog(frame, "Player " + (2) + ", Enter your name: ");
		name = (name == null || name.length() == 0) ? "Evil Bob" : name;
		game.getPlayer(1).setName(name);
		
		
	}

	

	// ************************************************************************
	// *** ConnectGUI: Modify the methods below to respond to Menu and Mouse click
	// events

	/**
	 * This method is called from the Menu event: New Game. ConnectGUI
	 */
	public void NewGame()
	{
		cleanBoard(); //cleans the board initialises everything again. hopefully
		System.out.println("New game selected");
		this.game = new Game();
		this.game.startGame();
		updateBoard();
		// Initialise your game
	}

	/**
	 * This method is called from the Menu event: Load Game. ConnectGUI
	 * cleans board, gets user input and loads selected file.
	 * can get stuck in an infinite loop same as the loadGame in the Game class.
	 */
	public void LoadGame()
	{
		cleanBoard();
		System.out.println("Load game selected");
		game = new Game();
		String fileName = JOptionPane.showInputDialog(frame, "Please enter the name of the save file you want to load ");
		while(!new File(game.getPath() + fileName).exists())
		{
			JOptionPane.showMessageDialog(frame, "This file doesn't exist please choose another name", "Error!", JOptionPane.ERROR_MESSAGE);
			fileName = JOptionPane.showInputDialog(frame, "Please enter the name of the save file you want to load  ");
		}
		File f = new File(game.getPath() + fileName);
		game.loadGame(f);
		updateBoard();
	}

	/**
	 * This method is called from the Menu event: Save Game. ConnectGUI
	 */
	public void SaveGame()
	{
		System.out.println("Save game selected");
		String fileName = JOptionPane.showInputDialog(frame, "Please name this save file ");
		while(new File(game.getPath() + fileName).exists())
		{
			JOptionPane.showMessageDialog(frame, "This file already exists please choose another name", "Error!", JOptionPane.ERROR_MESSAGE);
			fileName = JOptionPane.showInputDialog(frame, "Please name this save file ");
		}
		File f = new File(game.getPath() + fileName);
		game.saveGame(f);
		updateBoard();
	}

	/**
     * This method is called from the Mouse Click event.
     * Checks if what has been hit, sets element to found.
     * updates board, and if applicable updates points
     */
    public void clickSquare(int row, int col)
    {
    	
    	
        System.out.println("Clicked square at (" + row + ", " + col + ")");
        board[][] currentBoard = game.getBoard();
        if(!currentBoard[row][col].found)
        {
  	  		game.checkHit(row, col, currentBoard, game.getPlayer());
  			currentBoard[row][col].found = true;
  			updateBoard();
  			label.setText("Turn = Player " + (game.getTurn()+1) + ", Name = " + game.getPlayer().getName() + ", Score = " + game.getPlayer().getPoints());

        }
        
    }

    /**
     * cleans the text from the buttons
     */
    public void cleanBoard()
    {
		for (int i = 0; i < GRID_SIZE_Y; i++)
		{
			for (int j = 0; j < GRID_SIZE_X; j++)
			{
				buttonArray[i][j].setText("");
			}
		}
    }
    /**
     * displays the board for the current player
     * by setting text in the buttons
     */
	public void updateBoard()
	{
		String text = " ";
		board[][] board = game.getBoard();
		
		for (int i = 0; i < GRID_SIZE_Y; i++)
		{
			for (int j = 0; j < GRID_SIZE_X; j++)
			{
				if (board[i][j].found)
				{
					if (board[i][j].m != 0)
					{
						text = "" + game.creatureChars[game.creatureType[board[i][j].m - 1]];
					}
					else
					{
						text = "!";
					}
					buttonArray[i][j].setText(text);
				}
				
			}
		}
	}
}
