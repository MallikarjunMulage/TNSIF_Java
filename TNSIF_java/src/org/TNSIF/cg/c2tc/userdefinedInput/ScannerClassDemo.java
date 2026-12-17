package org.TNSIF.cg.c2tc.userdefinedInput;
import java.util.Scanner;
public class ScannerClassDemo {
	
	public static void main (String[]args) {
		Scanner input= new Scanner(System.in);
		System.out.println("Eneter your name");
		String studentName=input.nextLine();
		System.out.println("Enter your age");
		int age=input.nextInt();
		input.close();
	}

}
