package org.TNSIF.cg.c2tc.userdefinedInput;
import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		System.out.println("Enter the string");
		char ch=input.next().charAt(3);
		System.out.println("The first character of the string is :"+ch);
		input.close();
		
		

	}

}
