package org.tnsif.cg.c2tc.super_this_instanceofDemo;


class patient{
	double consultationFee=500;
}
class InsuredPatient extends patient{
	double consulationFee=100;
	
	 void showFee() {
		 System.out.println("Fee with insurance:"+consultationFee);
		 System.out.println("Normal fee:"+ super.consultationFee);
	 }
}
 
public class SuperOnVariableDemo {
	public static void main(String[]args) {
		InsuredPatient insuredpatient=new InsuredPatient();
		insuredpatient.showFee();
	}

}
