package bob;

import java.io.Serializable;
/**
 * Stores information about a player
 * @author F. Szubert
 */
public class Player implements Serializable
{
	private int points;
	private String name;
	private int health; //I was going to do the additional requirements with the booby traps
	//but once I started the GUI I lost all motivation for it
	
	/**
	 * constructor for the Player class
	 */
	public Player()
	{
		points = 0;
		name = "";
		health = 100;
	}
	/**
	 * Constructor for the Player class
	 * takes a parameter to set a name
	 * @param n, name
	 */
	public Player(String n)
	{
		points = 0;
		name = n;
		health = 100;
	}
	/**
	 * Constructor for the Player class
	 * takes a parameter to set a name, points, and health
	 * @param n, name
	 */
	public Player(int points, String name, int health)
	{
		this.points = points;
		this.name = name;
		this.health = health;
	}
	
	/**
	 * Displays all player details
	 */
	public void displayDetails()
	{
		System.out.println("Player: " + getName() + "\nHealth: " + getHealth() + "\nScore: " + getPoints());
	}
	
	/**
	 * sets the name variable
	 * @param n, name
	 */
	public void setName(String n)
	{
		this.name = n;
	}
	/**
	 * returns the name variable
	 * @return name
	 */
	public String getName()
	{
		return this.name;
	}
	
	/**
	 * change the amount of points a player has 
	 * @param p, amount of points to be added or taken away
	 */
	public void changePoints(int p)
	{
		this.points += p;
	}
	/**
	 * returns the number of points a player has
	 * @return points
	 */
	public int getPoints()
	{
		return this.points;
	}
	
	/**
	 * adds or takes away health from the player
	 * @param h, health
	 */
	public void changeHealth(int h)
	{
		this.health += h;
	}
	/**
	 * returns the amount of health a player has
	 * @return health
	 */
	public int getHealth()
	{
		return this.health;
	}
}
