package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Person5{
	
}
class Employe extends Person5{
	
}
class Manager extends Employe{
	
}



public class InstanceOfDemo {
	
	public static void main(String[]args) {
		Person5 Person=new Person5();
		Employe emp=new Employe();
		Manager manager=new Manager();
		System.out.println("emp instanceof Employee");
		System.out.println("emp instanceof person5");
		System.out.println("emp instanceof manager");
		System.out.println("manager instanceof manager");
		System.out.println("manager instanceof Employee");
		System.out.println("manager instanceof Person5");
		System.out.println("Person instanceof Employee");
		System.out.println("person instanceof Manager");
		System.out.println("Person instanceof Person5");
		
		
		
	}

}
