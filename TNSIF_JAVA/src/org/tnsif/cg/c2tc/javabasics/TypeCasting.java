package org.tnsif.cg.c2tc.javabasics;

public class TypeCasting {
	public static void main(String[]args) {
 
		
		//implicit casting
		//shopping cart
		
		int quantity=3;
		double pricePerItem=99.50;
		double totalprice=quantity*pricePerItem; //int->double
		
		//Explicity casting
		
		double discount=10.75;
		int roundeddiscount= (int)discount;//explicity
		
		double finalAmount= totalprice-roundeddiscount;
		
		System.out.println("online Shooping Summary");
		System.out.println("Items Bought: "+quantity);
		System.out.println("Peice per Item:"+pricePerItem);
		System.out.println("Total");
		System.out.println("Discount:"+discount);
		System.out.println("RoundedDiscount:"+roundeddiscount);
		System.out.println("FinalAmount:"+finalAmount);
		
}
}