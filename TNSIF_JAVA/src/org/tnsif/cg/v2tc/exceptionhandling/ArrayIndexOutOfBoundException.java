package org.tnsif.cg.v2tc.exceptionhandling;

public class ArrayIndexOutOfBoundException {
	public static void main(String[]args) {
		int arr[]=new int[4];
		try {
			int i=arr[5];
			System.out.println(i);
		}catch(Exception e)
		{
			System.out.println(e);
		}
		}
	}

