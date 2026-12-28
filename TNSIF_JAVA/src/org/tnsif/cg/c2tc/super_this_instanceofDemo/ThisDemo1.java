package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Person{
	private String name;
	private int age;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	void displayDetails()
	{
		System.out.println("Name :"+ name);
		System.out.println("Age :"+age);
	}
}
public class ThisDemo1 {
	public static void main(String[]args) {
		Person p1=new Person();
		p1.setName("prapthi");
		p1.setAge(23);
		
		Person p2=new Person();
		p2.setName("hari");
		p2.setAge(22);
		 
		System.out.println("First Person Details");
		p1.displayDetails();
		
		System.out.println("Second Person Details");
		p2.displayDetails();
		
		
	}

}
