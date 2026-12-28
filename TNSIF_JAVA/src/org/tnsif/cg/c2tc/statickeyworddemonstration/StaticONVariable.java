package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Student{
	static String collageName="TNSIF";
	static int totalStudent=0;
	String name;
	
	Student(String name){
		this.name=name;
		totalStudent++;
	}
	void show() {
		System.out.println("Name:"+name+" "+"&illageName:"+collageName);
	}
}

public class StaticONVariable {
	public static void main(String[]args) {
		Student Student1=new Student("Ravi");
		Student Student2=new Student("Meena");
		
		Student1.show();
		Student2.show();
		System.out.println("Total Student:"+Student.totalStudent);
		
		
	}

}
