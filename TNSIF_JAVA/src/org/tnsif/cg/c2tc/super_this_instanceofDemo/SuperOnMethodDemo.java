package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1
{
	String patientID="p201";
	String name="prapthi";
	void showBill() {
		System.out.println("Patient ID : "+patientID);
		System.out.println("Name"+name);
	}
	
}
class InsuredPatient1 extends Patient1{
	String InsuredCompany="star Health";
	void showBill() {
		super.showBill();
		System.out.println("InsuredCompany : "+InsuredCompany);
	}
}

public class SuperOnMethodDemo {
	public static void main(String[]args) {
		InsuredPatient1 insuredcompany=new InsuredPatient1();
		insuredcompany.showBill();
		
		
				
	}

}
