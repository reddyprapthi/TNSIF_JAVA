package org.tnsif.cg.c2tc.oops;

class ShopBill{
	double calculauteBill(double price) {
		return price;
	}
	double calculateBill(double price,int quantity) {
		return price*quantity;
	}
	double calculateBill(double price,int quantity,double discountPercent) {
		double total=price*quantity;
		return total-(total-discountPercent/100);
	}
}



public class MethodOverLoadingDemo {
	public  static void main(String[]args) {
		ShopBill shopbill=new ShopBill();
		System.out.println("Single item bill:"+shopbill.calculateBill(100,9));
		System.out.println("Bill for 3 items:"+shopbill.calculateBill(100,3));
		System.out.println("Bill with 10% discount:"+shopbill.calculateBill(100,7));
		
	}

}
