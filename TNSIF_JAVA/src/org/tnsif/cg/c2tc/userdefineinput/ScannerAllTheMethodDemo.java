package org.tnsif.cg.c2tc.userdefineinput;
import java.util.Scanner;
public class ScannerAllTheMethodDemo {
	public static void main(String[]args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your name");
		String name=scan.nextLine();
		
		System.out.println("Enter your age");
		int age=scan.nextInt();
		
		System.out.println("Enter your height");
		float height=scan.nextFloat();
		
		System.out.println("Are you a student");
		boolean is_student=scan.nextBoolean();
		
		System.out.println("Enter your aadhar number");
		long aadhar=scan.nextLong();
		scan.nextLine();
		
		System.out.println("enter your favotite teacher");
		String teacher=scan.nextLine();
		
		System.out.println("enter your hobby");
		String hobby=scan.nextLine();
		
		System.out.println("enter your reading time in a minutes");
		byte readingTime=scan.nextByte();
		
		System.out.println("enter your CGPA");
		double CGPA=scan.nextDouble();
		
		System.out.println("enter your siblings");
		short siblings=scan.nextShort();
		
		System.out.println("Student information");
		System.out.println("Name"+name);
		System.out.println("Age"+age);
		System.out.println("Height"+height);
		System.out.println("is_student"+is_student);
		System.out.println("aadhar"+aadhar);
		System.out.println("Favorite Teacher :"+teacher);
		System.out.println("Hobby"+hobby);
		System.out.println("Reading time :"+readingTime);
		System.out.println("cgpa  :"+CGPA);
		System.out.println("Siblings :"+siblings);
		
	}

}
