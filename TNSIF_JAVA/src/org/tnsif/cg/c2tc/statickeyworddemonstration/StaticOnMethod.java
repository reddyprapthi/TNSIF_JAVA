package org.tnsif.cg.c2tc.statickeyworddemonstration;

class BillUtil{
	static double calaculateGST(double amount,double gstPercent) {
		return amount*gstPercent/100;
	}
	static double getTotal(double amount,double gstPercent) {
	return amount+calaculateGST(amount,gstPercent);
}

public class StaticOnMethod {
	public static void main(String[]args) {
		System.out.println("Item 1 GST:"+BillUtil.calaculateGST(1000,18));
		System.out.println("Item 1 total:"+BillUtil.getTotal(1000,18));
		
		System.out.println("Item 2 GST:"+BillUtil.calaculateGST(500,5));
		System.out.println("Item 2 total:"+BillUtil.getTotal(500,7));
	}

}
}
