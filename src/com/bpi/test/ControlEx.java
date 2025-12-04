package com.bpi.test;
import java.util.Scanner;

public class ControlEx {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter your age: ");
		
		int age = scanner.nextInt();
		
		if (age < 18) {
			System.out.println("Minor");
		} else if (age >= 18 && age <=59) {
			System.out.println("Adult");
		} else if (age >= 60) {
			System.out.println("Senior");
		}
		
		scanner.close();
		
	}

}
