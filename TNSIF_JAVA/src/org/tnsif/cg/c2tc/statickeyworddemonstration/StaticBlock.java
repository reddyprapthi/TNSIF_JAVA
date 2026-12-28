package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoApp{
	static int maxPlayers;
	static int tokenPerPlayer;
	String playerName;
	
	 static {
		 maxPlayers=4;
		 tokenPerPlayer=4;
		 System.out.println("Static block: Ludo rules loaded");
	 }
	 LudoApp(String playerName){
		 this.playerName=playerName;
		 System.out.println("Constructor:"+playerName+"joined");
	 } 
	 void showPlayer() {
		 System.out.println(playerName+"has"+tokenPerPlayer+"tokens");
	 }
	
}


public class StaticBlock {
	public static void main(String[]args) {
		LudoApp ludo1=new LudoApp("Ravi");
		LudoApp ludo2=new LudoApp("Meena");
		
		ludo1.showPlayer();
		ludo2.showPlayer();
		System.out.println("-----------");
		System.out.println("Max players :"+LudoApp.maxPlayers);
	}

}
