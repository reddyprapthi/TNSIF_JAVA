package org.tnsif.cg.c2tc.oops;

class Bank{
	void getLoanInterestRate()
	{
		System.out.println("General bank interest rate");
	}
}
class Sbi extends Bank{
	void getLoanInterestRate() {
		System.out.println("SBI Interest rate:7%");
	}
}

class HDFC extends Bank{
	void getLoanInterestRate() {
		System.out.println("HDFC interest rate:7.6%");
	}
}
public class MethodOverRiding {
public static void main(String[]args) {
	Sbi sbi=new Sbi();
	sbi.getLoanInterestRate();
	HDFC hdfc=new HDFC();
	hdfc.getLoanInterestRate();
}
}
