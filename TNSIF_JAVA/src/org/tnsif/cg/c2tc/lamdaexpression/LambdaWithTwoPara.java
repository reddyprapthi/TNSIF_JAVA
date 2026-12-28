package org.tnsif.cg.c2tc.lamdaexpression;
 @FunctionalInterface
interface Salary1{
	double calculate (double salary,double bonusPercentage);
}
public class LambdaWithTwoPara {
	public static void main(String[]args) {
		Salary1 Totalsalary=(salary,bonus)->salary+(salary*bonus/100);
		
		double result=Totalsalary.calculate(40000, 10);
		System.out.println("Total Salary after bonus"+result);
	}

}
