import java.util.*;
import java.io.*;
public class DBTOP
{
	/*
	 *Development List:
	 *Full character roster
	 *More fighting mechanics?
	 *Map system?
	 *Multihit support
	 */
	public static void main(String[] args)throws IOException
    {
    	Scanner keyboard = new Scanner(System.in);
    	Scanner words = new Scanner(System.in);

    	Character goku = new Character("Goku", "Super Saiyan Blue", true);
    	goku.add(new Attack("Dragon Rush", 8, 3, 20, false, false));
    	goku.add(new Attack("Kaioken x10", 0, 0, 30, false, true));
    	goku.add(new Attack("Kamehameha", 8, 5, 40, false, false));
    	goku.add(new Attack("Spirit Bomb", 4, 14, 100, true, false));

    	Character vegeta = new Character("Vegeta", "Super Saiyan Blue", true);
    	vegeta.add(new Attack("Lucora Gun", 6, 4, 20, false, false));
    	vegeta.add(new Attack("Big Bang", 10, 3, 30, false, false));
    	vegeta.add(new Attack("Galick Gun", 10, 5, 50, false, false));
    	vegeta.add(new Attack("Final Flash", 6, 10, 100, true, false));

    	Character piccolo = new Character("Piccolo", "Orange Piccolo", true);
    	piccolo.add(new Attack("Hellzone Grenade", 2, 12, 20, false, false));
    	piccolo.add(new Attack("Light Grenade", 6, 5, 30, false, false));
    	piccolo.add(new Attack("Special Beam Cannon", 8, 5, 40, false, false));
    	piccolo.add(new Attack("Hyper Explosive Demon Wave", 2, 30, 100, true, false));

    	Character futuretrunks = new Character("Future Trunks", "Super Saiyan Rage", true);
    	futuretrunks.add(new Attack("Dragon Rush", 8, 3, 20, false, false));
    	futuretrunks.add(new Attack("Kaioken x10", 0, 0, 30, false, true));
    	futuretrunks.add(new Attack("Masenko", 8, 5, 40, false, false));
    	futuretrunks.add(new Attack("Spirit Bomb", 4, 14, 100, true, false));


    	Character gokublack = new Character("Goku Black", "Super Saiyan Rose", false);
    	gokublack.add(new Attack("Black Power Ball", 8, 3, 30, false, false));
    	gokublack.add(new Attack("God Split Cut", 8, 4, 30, false, false));
    	gokublack.add(new Attack("Black Kamehameha", 8, 5, 40, false, false));
    	gokublack.add(new Attack("Work of a God", 12, 5, 100, true, false));

    	Character broly = new Character("Broly", "Legendary Super Saiyan", false);
    	broly.add(new Attack("Eraser Cannon", 8, 3, 20, false, false));
    	broly.add(new Attack("Gigantic Fury", 8, 5, 30, false, false));
    	broly.add(new Attack("Wrathful Charge", 6, 5, 40, false, false));
    	broly.add(new Attack("Gigantic Roar", 8, 8, 100, true, false));

		Character perfectcell = new Character("Perfect Cell", "Super Perfect Cell", false);
		perfectcell.add(new Attack("Psycho Crash", 6, 4, 20, false, false));
    	perfectcell.add(new Attack("Perfect Combination", 10, 3, 30, false, false));
    	perfectcell.add(new Attack("Kamehameha", 8, 5, 40, false, false));
    	perfectcell.add(new Attack("Solar Kamehameha", 8, 8, 100, true, false));


		Character gohan = new Character("Gohan", "Super Saiyan Beast", true);
		Character android18 = new Character("Android 18", "Android 17 and 18", true);
		Character android16 = new Character("Android 16", "Desperate", false);

		Character frieza = new Character("Frieza", "Golden Frieza", false);
    	Character jiren = new Character("Jiren", "Full Power Jiren", false);
    	Character bardock = new Character("Bardock", "Super Saiyan", true);
    	/*Character roshi
    	Character kefla
    	Character android21
    	Character videl
    	Character cooler
    	Character gtgoku
    	Character ginyu*/



    	Character[] roster = new Character[10];
    	roster[0] = goku;
    	roster[1] = vegeta;
    	roster[2] = piccolo;
    	roster[3] = gohan;
    	roster[4] = futuretrunks;

    	roster[5] = broly;
    	roster[6] = gokublack;
    	roster[7] = frieza;
    	roster[8] = perfectcell;
    	roster[9] = jiren;

    	System.out.println("How many people are playing Dragon Ball: Tournament of Power?");
    	int playercount = keyboard.nextInt();
    	Character[] order = new Character[playercount];
    	System.out.println("\nCharacter Roster\n");
    	System.out.println("Heroes:");
    	for(int a = 0; a < roster.length/2; a++)
    	{
    		System.out.println(a+1 + ". " + roster[a].name());
    	}
    	System.out.println("\nVillains:");
    	for(int a = roster.length/2; a < roster.length; a++)
    	{
    		System.out.println(a+1 + ". " + roster[a].name());
    	}

    	for(int a = 0; a < playercount; a++)
    	{
    		System.out.println("Select your characters!");
    		int choice = keyboard.nextInt();
    		order[a] = roster[choice-1];
    		System.out.println(roster[choice-1].name() + " has been chosen! \n");
    	}

    	int good = 0;
    	int bad = 0;

    	for(int a = 0; a < order.length; a++)
    	{
    		if(order[a].hero())
    		{
    			good++;
    		}
    		else
    		{
    			bad++;
    		}
    	}
    	Character[] heroes = new Character[good];
    	Character[] villains = new Character[bad];

    	good = 0;
    	bad = 0;
    	for(int a = 0; a < order.length; a++)
    	{
    		if(order[a].hero())
    		{
    			heroes[good] = order[a];
    			good++;
    		}
    		else
    		{
    			villains[bad] = order[a];
    			bad++;
    		}
    	}
    	for (int i = 1; i < order.length; i++) {
    		Character key = order[i];
    		int j = i - 1;
    		while( j >= 0 && order[j].speed() > key.speed()){
    			order[j+1]=order[j];
    			j = j - 1;
    		}
    		order[j + 1] = key;
    	}

    	while(true)
    	{
    		for(int a = 0; a < playercount; a++)
    		{
    			boolean summoned = false;
    			if(order[a].name().equals("Goku"))
    			{
    				order[a].time();
    			}

    			Character[] enemyteam;
    			Character[] friendlyteam;
    			if(order[a].hero())
    			{
    				enemyteam = villains;
    				friendlyteam = heroes;
    			}
    			else
    			{
    				enemyteam = heroes;
    				friendlyteam = villains;
    			}

    			for(int b = 1; b < 4; b++)
    			{
    				boolean herolose = true;
    				boolean villainlose = true;
    				for(int spotted = 0; spotted < heroes.length; spotted++)
    				{
    					if(heroes[spotted].health() > 0)
    					{
    						herolose = false;
    					}
    				}
    				if(herolose)
    				{
    					System.out.println("All heroes have been defeated! The villains win!");
    					System.exit(0);
    				}

    				for(int spotted = 0; spotted < villains.length; spotted++)
    				{
    					if(villains[spotted].health() > 0)
    					{
    						villainlose = false;;
    					}
    				}
    				if(villainlose)
    				{
    					System.out.println("All heroes have been defeated! The villains win!");
    					System.exit(0);
    				}

    				if(order[a].health() <= 0)
    				{
    					System.out.println(order[a].name() + " is dead!");
    					break;
    				}


    				boolean activated = order[a].kaioken();

    				if(order[a].name().equals("Goku") && activated == true && order[a].duration() <= 0)
    				{
    					order[a].changeKaioken();
    					System.out.println("Goku's Kaioken x10 has run out!");
    				}
    				System.out.println("");
    				System.out.println(order[a].name() + ", it's action " + b + "! What would you like to do?");
    				System.out.println("1. Charge Ki");
    				System.out.println("2. Heal");
    				System.out.println("3. Attack");
    				System.out.println("4. Use a card");
    				System.out.println("5. Skip turn");
    				System.out.println("6. Change values");
    				System.out.println("7. Transform");
    				System.out.println("8. Check turn order");
    				int input = keyboard.nextInt();
    				if(input == 1)
    				{
    					if(order[a].ki() < 200)
    					{
    						order[a].charge(10);
    						if(order[a].ki() > 200)
    						{
    							order[a].changeKi(200);
    						}
    						System.out.println(order[a].name() + " charged 10 ki! " + order[a].name() + " has " + order[a].ki() + " ki now.");
    					}
    					else
    					{
    						System.out.println(order[a].name() + " already has " + order[a].ki() + " ki!");
    						System.out.println("Action cancelled.");
    						b--;
    					}
    				}
    				if(input == 2)
    				{
    					if(order[a].health() < 100)
    					{
    						int temp = (int)(Math.random()*6+1);
    						order[a].heal(temp);
    						if(order[a].health() > 100)
    						{
    							order[a].changeHP(100);
    						}
    						System.out.println(order[a].name() + " has healed " + temp + " health!" + order[a].name() + " has " + order[a].ki() + " health now.");
    					}
    					else
    					{
    						System.out.println(order[a].name() + " already has " + order[a].health() + " health!");
    						System.out.println("Action cancelled.");
    						b--;
    					}
    				}
    				if(input == 3)
    				{
    					int num;
    					System.out.println("What attack will you use? You have " + order[a].ki() + " ki.");
    					for(int c = 1; c < 5; c++)
    					{
    						System.out.println(c + ". " + order[a].attack(c-1).name() + " (" + order[a].attack(c-1).cost() + " ki, " + order[a].attack(c-1).dice() + "d" + order[a].attack(c-1).damage() + ")");
    					}
    					num = keyboard.nextInt()-1;
    					System.out.println("Who will you attack?");
    					for(int d = 0; d < enemyteam.length; d++)
    					{
    							System.out.println(d+1 + ". " + enemyteam[d].name() + " (" + enemyteam[d].health() + " HP)");
    					}
    					int num2 = keyboard.nextInt()-1;

    					System.out.println("Vanish?");
    					System.out.println("0 = Nobody won vanish");
    					System.out.println("1 = Attacker won vanish");
    					System.out.println("2 = Defender won vanish");
    					int van = keyboard.nextInt();

    					/*if((order[a].attack(num2).ultimate() == true) && (order[a].transformed() == false))
						{
							System.out.println("Error, " + order[a].name() + " is not transformed to use " + order[a].attack(num).name());
							System.out.println("Action cancelled.");
							b--;
						}*/
						if(false)
						{
						}
						else
						{
							if(order[a].ki() < order[a].attack(num2).cost())
							{
								System.out.println("Error, " + order[a].name() + " does not have enough ki to use " + order[a].attack(num).name() + ".");
								System.out.println("Action cancelled.");
								b--;
							}
							else
							{
								order[a].attack(num,enemyteam[num2], van);
							}
						}
    				}
    				if(input == 4)
    				{
    					System.out.println("What card would you like to use? You have " + order[a].ki() + " ki, " + order[a].health() + " health, and " + order[a].damage() + " damage dealt.");
    					System.out.println("1. Senzu Bean");
    					System.out.println("2. Half Senzu Bean");
    					System.out.println("3. Ramen");
    					System.out.println("4. Ki Capsule");
    					System.out.println("5. Scanner");
    					System.out.println("6. Frieza Force");
    					System.out.println("7. Dragon Balls");
    					System.out.println("8. Dragon Radar");
    					System.out.println("9. Time Machine");
    					int num = keyboard.nextInt();
    					if(num == 1)
    					{
    						order[a].heal(50);
    						System.out.println(order[a].name() + " has healed 50 health! " + order[a].name() + " now has " + order[a].health() + " health!");
    					}
    					if(num == 2)
    					{
    						order[a].heal(25);
    						System.out.println(order[a].name() + " has healed 50 health! " + order[a].name() + " now has " + order[a].health() + " health!");
    					}
    					if(num == 3)
    					{
    						order[a].heal(25);
    						order[a].charge(10);
    						System.out.println(order[a].name() + " has healed 50 health! " + order[a].name() + " now has " + order[a].health() + " health!");
    						System.out.println(order[a].name() + " has charged 10 ki! " + order[a].name() + " now has " + order[a].ki() + " ki!");
    					}
    					if(num == 4)
    					{
    						order[a].charge(100);
    						if(order[a].ki() > 200)
    						{
    							order[a].changeKi(200);
    						}
    						System.out.println(order[a].name() + " has charged 100 health! " + order[a].name() + " now has " + order[a].ki() + " ki!");
    					}
    					if(num == 5)
    					{
    						System.out.println(order[a].name() + " has used a Scanner!");
    					}
    					if(num == 6)
    					{
    						System.out.println(order[a].name() + " has hired the Frieza Force to steal an item!");
    					}
    					if(num == 7)
    					{
    						if(summoned == true)
    						{
    							System.out.println("The 7 Dragon Balls are all stone, rendering them unusable!");
    							System.out.println("Action cancelled.");
    							b--;
    						}
    						else
    						{
    							System.out.println("Would you like to summon the Wish-Making Dragon, Shenron, with all 7 Dragon Balls?");
    							String temp = words.nextLine();
    							if(temp.equals("Yes"))
    							{
    								System.out.println(order[a].name() + " has summoned Shenron!");
    								System.out.println("Shenron: " + order[a].name() + ", you may make one wish. What will you wish for?");
    								System.out.println("1. Restoration \t Restore all team members to full HP");
    								System.out.println("2. Power \t Restore all team members to max Ki");
    								System.out.println("3. Revival \t Revive a dead team member to 50 HP");
    								System.out.println("4. Transformation \t Transform a team member to their full potential!");
    								int number = keyboard.nextInt();
    								if(number == 1)
    								{
    									System.out.println(order[a].name() + " has wished for Restoration!");
    									for(int e = 0; e < friendlyteam.length; e++)
    									{

    									}
    								}
    								if(number == 2)
    								{
    									System.out.println(order[a].name() + " has wished for Power!");
    								}
    								if(number == 3)
    								{
    									System.out.println(order[a].name() + " has wished for Revival!");
    								}
    								if(number == 4)
    								{
    									System.out.println(order[a].name() + " has wished for Transformation!");
    								}
    								System.out.println("After this wish, the 7 Dragon Balls turn into stone, flying back to Earth.");
    								summoned = true;
    							}
    							else
    							{
    								System.out.println("Would you like to use a Dragon Ball to draw two random cards from the deck?");
    								if(temp.equals("Yes"))
    								{
    									System.out.println(order[a].name() + " has used a Dragon Ball to draw two cards!");
    								}
    							}
    						}
    					}
    					if(num == 8)
    					{
    						System.out.println(order[a].name() + " has used a Dragon Radar!");
    					}
    					if(num == 9)
    					{
    						b-=3;
    						System.out.println(order[a].name() + " has used a time machine to get 3 extra actions!");
    					}
    				}
    				if(input == 5)
    				{
    					System.out.println("Would you like to skip one action or one turn?");
    					System.out.println("1. One action");
    					System.out.println("2. One turn");
    					int num = keyboard.nextInt();
    					if(num == 1)
    					{
    						System.out.println("Action skipped.");
    					}
    					if(num == 2)
    					{
    						System.out.println("Are you sure you want to skip your turn?");
    						String woohoo = words.nextLine();
    						if(woohoo.equals("Yes"))
    						{
    							System.out.println("Turn skipped.");
    							break;
    						}
    						else
    						{
    							System.out.println("Action cancelled.");
    							b--;
    						}
    					}
    				}
    				if(input == 6)
    				{
    					System.out.println("What value will you change?");
    					System.out.println("1. Ki");
    					System.out.println("2. Health");
    					System.out.println("3. Damage");
    					System.out.println("4. Transformation");
    					int num = keyboard.nextInt();
    					if(num == 1)
    					{
    						System.out.println(order[a].name() + " currently has " + order[a].ki() + " ki. What would you like to change the ki to?");
    						order[a].changeKi(keyboard.nextInt());
    						System.out.println(order[a].name() + " now has " + order[a].ki() + " ki.");
    					}
    					if(num == 2)
    					{
    						System.out.println(order[a].name() + " currently has " + order[a].health() + " health. What would you like to change the health to?");
    						order[a].changeHP(keyboard.nextInt());
    						System.out.println(order[a].name() + " now has " + order[a].health() + " health.");
    					}
    					if(num == 3)
    					{
    						System.out.println(order[a].name() + " currently has " + order[a].damage() + " damage dealt. What would you like to change the damage to?");
    						order[a].changeDamage(keyboard.nextInt());
    						System.out.println(order[a].name() + " now has " + order[a].damage() + " damage dealt.");
    					}
    					if(num == 4)
    					{
    						System.out.println(order[a].name() + " currently is not transformed. Would you like to transform into " + order[a].transformation() + "?");
    						String temp = words.nextLine();
    						if(temp.equals("Yes"))
    						{
    							order[a].charge(100);
    							order[a].changeDamage(100);
    							order[a].transform();
    						}
    						else
    						{
    							System.out.println("Action cancelled.");
    							b--;
    						}
    					}
    				}
    				if(input == 7)
    				{
    					if(order[a].transformed() == true)
    					{
    						System.out.println(order[a].name() + " is already transformed!");
    						System.out.println("Action cancelled.");
    						b--;
    					}
    					else
    					{
    						System.out.println("Are you sure you want to transform? Transforming will take all 3 of your actions and 100 ki, but you'll heal to max, unlock your ultimate move, and gain a 1.5x damage buff. Are you sure?");
    						String woohoo = words.nextLine();
    						if(woohoo.equals("Yes"))
    						{
    							order[a].transform();
    							if(order[a].transformed() == false)
    							{
    								System.out.println("Action cancelled.");
    								b--;
    							}
    							else
    							{
    								break;
    							}
    						}
    						else
    						{
    							System.out.println("Action cancelled.");
    							b--;
    						}
    					}
    				}
    				if(input == 8)
    				{
    					System.out.println("");
    					for(int c = 0; c < order.length; c++)
    					{
    						System.out.print(c+1 + ". " + order[c].name());
    						if(order[c].health() <= 0)
    						{
    							System.out.println(" (DEAD)");
    						}
    						else
    						{
    							System.out.println("");
    						}
    					}
    					System.out.println("It is currently " + order[a].name() + "'s turn.");
    					b--;
    				}
    				if(input == 9)
    				{
    					System.out.println("One turn has been refunded.");
    					b-=2;
    				}
    			}
    		}
    	}
    }
}

class Character
{
	String name;
	String transformation;
	ArrayList<Attack> moves;
	int health;
	int ki;
	int damage;
	boolean transformed;
	int speed;
	boolean kaioken;
	int duration;
	boolean hero;

	Character(String n, String t, boolean h)
	{
		name = n;
		transformation = t;
		health = 100;
		ki = 100;
		damage = 0;
		speed = (int)(Math.random()*20+1);
		kaioken = false;
		moves = new ArrayList<Attack>();
		duration = 0;
		hero = h;
	}

	public void add(Attack move)
	{
		moves.add(move);
	}

	public Attack attack(int number)
	{
		return moves.get(number);
	}

	public void attack(int number, Character defend, int vanish)
	{
		double modifier = 1;
		if(this.transformed())
		{
			modifier = 1.5;
			System.out.println(this.name() + " is transformed in " + this.transformation() + "! This attack will deal 1.5x damage!");
		}
		Attack temp = moves.get(number);
		if(temp.kaioken())
		{
			duration = 4;
			kaioken = true;
			System.out.println(this.name() + " has activated Kaioken x10!");
			return;
		}
		if(this.kaioken())
		{
			modifier += 0.25;
			System.out.println(this.name() + " has Kaioken x10! This attack will deal 1.25x damage!");
		}
		if(temp.ultimate())
		{
			System.out.println(this.name() + " is unleashing their ultimate attack! " + defend.name() + " can't defend against this!");
		}
		if(vanish == 1 && temp.ultimate() == false)
		{
			System.out.println(this.name() + " vanishes behind " + defend.name() + " for a surprise attack!");
		}
		else
		{
			if(vanish == 2 && temp.ultimate() == false)
			{
				System.out.println(defend.name() + " vanishes right as " + this.name() + " attacks, taking minimal damage!");
				modifier /= 2;
			}
		}
		if(temp.ultimate() == false && vanish == 0)
		{
			int attacker = (int)(Math.random()*20+1);
			System.out.println(this.name() + " rolled " + attacker + "!");
			int defender = (int)(Math.random()*20+1);
			System.out.println(defend.name() + " rolled " + defender + "!");
			if(attacker > defender)
			{
				System.out.println(this.name() + " landed a successful attack!");
			}
			if(defender > attacker)
			{
				System.out.println(defend.name() + " defended successfully!");
				modifier /= 2;
			}
		}
		ki -= temp.cost();
		double wow = 0;
		System.out.print(this.name() + " rolled ");
		for(int a = 0; a < temp.dice(); a++)
		{
			int roll = (int)(Math.random()*temp.damage()+1);
			System.out.print(roll + ", ");
			wow += roll;
		}
		System.out.println("for damage!");
		wow*=modifier;
		defend.hit(wow);
		damage += wow;
		System.out.println(this.name() + " dealt " + wow + " damage with " + temp.name() + "!");
		System.out.println(this.name() + " now has dealt " + this.damage() + " damage");
		System.out.println(defend.name() + " now has " + defend.health() + " health left");
		System.out.println(this.name() + " now has " + this.ki() + " ki");
	}

	public boolean transform()
	{
		if(ki < 100)
		{
			System.out.println("Error, " + this.name() + " does not have enough ki.");
			return false;
		}
		if(damage < 100)
		{
			System.out.println("Error, " + this.name() + " does not have enough damage.");
			return false;
		}
		if(ki >= 100 && damage >= 100)
		{
			transformed = true;
			ki -= 100;
			System.out.println(this.name() + " has transformed into " + transformation);
			return true;
		}
		return false;
	}

	public boolean transformed()
	{
		return transformed;
	}

	public String transformation()
	{
		return transformation;
	}

	public String name()
	{
		return name;
	}

	public int ki()
	{
		return ki;
	}

	public void charge(int temp)
	{
		ki += temp;
	}

	public int health()
	{
		return health;
	}

	public void heal(int temp)
	{
		health += temp;
	}

	public int damage()
	{
		return damage;
	}

	public int speed()
	{
		return speed;
	}

	public boolean hero()
	{
		return hero;
	}

	public boolean kaioken()
	{
		return kaioken;
	}

	public int duration()
	{
		return duration;
	}

	public void hit(double number)
	{
		health -= (int)number;
	}

	public void changeKi(int num)
	{
		ki = num;
	}

	public void changeHP(int num)
	{
		health = num;
	}

	public void changeDamage(int num)
	{
		damage = num;
	}

	public void changeKaioken()
	{
		kaioken = false;
	}

	public void time()
	{
		duration--;
	}
}

class Attack
{
	String name;
	int damage;
	int dice;
	int cost;
	boolean ultimate;
	boolean kaioken;

	public Attack(String n, int d, int die, int c, boolean yay, boolean kaio)
	{
		name = n;
		damage = d;
		dice = die;
		cost = c;
		ultimate = yay;
		kaioken = kaio;
	}

	public String name()
	{
		return name;
	}

	public int damage()
	{
		return damage;
	}

	public int cost()
	{
		return cost;
	}

	public boolean ultimate()
	{
		return ultimate;
	}

	public boolean kaioken()
	{
		return kaioken;
	}

	public int dice()
	{
		return dice;
	}
}