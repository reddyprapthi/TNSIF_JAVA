package org.tnsif.cg.c2tc.finalkeyworddemo;


class Bank1{
	final void showBankRules() {
		System.out.println("Rule:Minimum balance Rs.1000");
	}
	void interset() {
		System.out.println("Bank interest:4%");
	}}
	class SavingsAccount extends Bank1{
  
	void intrest() {
		System.out.println("Savings interest:6%");
	}}
public class FinalOnMethod {
	public static void main(String[]args) {
		SavingsAccount savings=new SavingsAccount();
		savings.showBankRules();
		savings.interset();
	}

}
