package com.bpi.test;
import java.util.Scanner;

public class OperatorEx {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Pls enter first integer: ");
		int firstNum = scanner.nextInt();
		
		System.out.print("Pls enter second integer: ");
		int secondNum = scanner.nextInt();
		
		int sum = firstNum + secondNum;
		int difference = firstNum - secondNum;
		int product = firstNum * secondNum;
		
		System.out.println("Sum: " + sum);
		System.out.println("Difference: " + difference);
		System.out.println("Product: " + product);
		scanner.close();
		
	}

}
