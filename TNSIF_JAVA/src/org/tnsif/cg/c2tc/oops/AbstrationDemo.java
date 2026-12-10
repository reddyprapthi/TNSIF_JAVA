package org.tnsif.cg.c2tc.opps;

import org.tnsif.cg.c2tc.opps.ATM;
import org.tnsif.cg.c2tc.opps.SBI;

abstract class ATM{
	 void WelcomeMessage()
	 {
		 System.out.println("Welcome to ATM");
	 }
	 abstract void insertCard();
	 abstract void enterPrint();
	 abstract void withDraw();
	 abstract void checkBalance();
 }
 class SBI  extends ATM{

	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		// TODO Auto-generated method stub
		
	}

	@Override
	void enterPrint() {
		System.out.println("Pim entered successfully");
		// TODO Auto-generated method stub
		
	}

	@Override
	void withDraw() {
		System.out.println("Enter the amount to withdraw");
		System.out.println("Please collect the cash");
		// TODO Auto-generated method stub
		
	}

	@Override
	void checkBalance() {
		System.out.println("your balance is displayed");
		// TODO Auto-generated method stub
		
	}
	 
 }


public class AbstrationDemo {
     public static void main(String[]args) {
    	 ATM sbi=new SBI();
    	 sbi.WelcomeMessage();
    	 sbi.insertCard();
    	 sbi.enterPrint();
    	 sbi.withDraw();
    	 sbi.checkBalance();
    	 
    	 
     }
}

