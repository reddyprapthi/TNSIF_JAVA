package org.tnsif.cg.v2tc.exceptionhandling;
import java.io.BufferedReader;
import java.io.FileReader;
public class IOException {
	public static void main(String[]args) {
		try {
			BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\dell\\Downloads\\demo.txt"));
			String data=" ";
			while((data=br.readLine())!=null)
			{
				System.out.println(data);
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
	

		}
	}

