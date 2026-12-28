package org.tnsif.cg.v2tc.exceptionhandling;

public class NullPointgerException {
	public static void main(String[]args) {
		try {
		String str=null;
		System.out.println(str.length());
	} catch(Exception e) {

			System.out.println(e);
		}
		System.out.println("Hello");
	}

}
