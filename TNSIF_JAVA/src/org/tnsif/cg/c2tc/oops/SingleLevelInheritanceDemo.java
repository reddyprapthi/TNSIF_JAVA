package org.tnsif.cg.c2tc.oops;

class BankAccount{
	double balance=100000;
	
	void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			
			System.out.println("Amount deposited:"+amount);
			System.out.println("Balance:"+balance);
	}
		else
		{
			System.out.println("Invalid deposit amount");
		}
}
	void withDraw(double amount) {
		if(amount>0 && amount<=2000)
		{
	
            balance=balance-amount;
            System.out.println("Amount withdraw:"+amount);
            System.out.println("Balance after withdraw:"+balance);
		}
	}}
class SavingsAccount extends BankAccount{
	void CalculateInterest()
	{
		double rate=5.0;
		double interest=balance*rate/100;
		
		balance=balance+interest;
		 System.out.println("Interset:"+interest);
		 System.out.println("Total Balance:"+balance);
	}
}

public interface SingleLevelInheritanceDemo {
	public static void main(String[]args) {
		SavingsAccount obj=new SavingsAccount();
		obj.deposit(3000);
		obj.withDraw(2000);
		obj.CalculateInterest();
		
	}

}
