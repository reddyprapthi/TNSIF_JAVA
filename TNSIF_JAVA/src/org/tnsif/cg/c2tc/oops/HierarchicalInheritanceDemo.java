package org.tnsif.cg.c2tc.oops;


class BankAccount2{
	double balance=20000;
	void deposite(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Deposite successful");
		}
		else {
			System.out.println("Invalid amount");
		}
	}
}
 class SavingAccount extends BankAccount2{
	 void calculateInterest() {
		 double interest=balance*5/100;
		 System.out.println("Intreset"+interest);
	 }
 }


class CurrentAccount extends BankAccount2{
	void withDraw(double amount) {
		double overdraftLimit=10000;
		if(amount<=balance+overdraftLimit) {
			balance=balance-amount;
			System.out.println("withdraw successful");
			System.out.println("balance:"+balance);
			
		}
		else {
			System.out.println("Overdraft limit exceeded");
		}
	}
}

public class HierarchicalInheritanceDemo {
	public static void main(String[]args) {
		SavingAccount savings=new SavingAccount();
		savings.deposite(10000);
		savings.calculateInterest();
		
		CurrentAccount current=new CurrentAccount();
		current.deposite(20000);
		current.withDraw(200);
		
	}

}
