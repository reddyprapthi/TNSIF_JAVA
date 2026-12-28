package org.tnsif.cg.c2tc.oops;

class BankAccount1{
	double balance=50000;
	void checkBalance()
	{
		System.out.println("Balance"+balance);
	}
}
 class LoanAmount extends BankAccount1{
	 double calculateInterest(double loanAmount,double rate) {
		 return loanAmount*rate/100;
	 }
 }
 
 class HomeLoanAmount extends LoanAmount{
	 void calculateTotal(double loanAmount,double interest)
	 {
		 double total=loanAmount+interest;
		 
		 System.out.println("Loan Amount:"+loanAmount);
		 System.out.println("Interest:"+total);
		 System.out.println("TotalAmount:"+total);
		 
		 
	 }
 }
public class MultiLevelInheritanceLevel {
	public static void main(String[]args) {
		HomeLoanAmount obj=new HomeLoanAmount();
		obj.checkBalance();
		double interset=obj.calculateInterest(100000,4);
		 obj.calculateTotal(100000, interset);
		
	}

}
