package org.tnsif.cg.c2tc.opps;

import org.tnsif.cg.c2tc.opps.ObjectDemo_FoodItem;

public class ObjectDemo_FoodItem {
	String name;
	double price;
	String category; 
	
	void displayDetails() {
		System.out.println("food name"+name);
		System.out.println("price:"+price);
		System.out.println("category:"+category);
		System.out.println("----------");
	}
	public static void main(String[]args) {
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem();
		item1.name="Bed Burgar";
		item1.price=129.44;
		item1.category="Fast Food";
		
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem();
		item2.name="Panner Pizza";
		item2.price=229.44;
		item2.category="fastfood";
		
		item1.displayDetails();
		item2.displayDetails();
		
		
		
	}
	
}
