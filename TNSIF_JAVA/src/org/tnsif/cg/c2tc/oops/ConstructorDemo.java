  package org.tnsif.cg.c2tc.oops;

class PUBGPlayer{
	int playerID;
	String playerName;
	String playerType;
	int health;
	
	PUBGPlayer()
	{
		playerID=0;
		playerName="Gust";
		playerType="Soldier";
		health=100;
		
		
	}
	
	PUBGPlayer(int playerID,String playerName, String playerType,int health)
	{
		this.playerID=playerID;
		this.playerName=playerName;
		this.playerType=playerType;
		this.health=health;
	}
	void displayPlayer() {
		System.out.println("playerID:"+playerID);
		System.out.println("playerName:"+playerName);
		System.out.println("PlayerType:"+playerType);
		System.out.println("Health:"+health);
		System.out.println("-----");
	}
}


public class ConstructorDemo {
    	 
    	 public static void main(String[]args) {
    		 PUBGPlayer pg1=new PUBGPlayer();
    		 System.out.println("Gust Player");
    		 pg1.displayPlayer();
    		 
    		 
    		 PUBGPlayer pg2=new PUBGPlayer(12,"Hema","Army",30);
    		 System.out.println("Registered Player");
    		 pg2.displayPlayer();

    	 }
     }
