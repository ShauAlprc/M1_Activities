package com.bpi.test;
import java.util.Scanner;

public class AgeEx {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter your age: ");
		
		String strAge = scanner.nextLine();
		
		int intAge = Integer.parseInt(strAge);
		double numDbl = Double.parseDouble(strAge);
		System.out.println("Your age as int: " + intAge);
		System.out.println("Your age as double: " + numDbl );
		
		scanner.close();
		
	}

}
