package com.bpi.test;
import java.util.Scanner;

public class NameEx {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("What is your name?");
		
		String name = scanner.nextLine();
		System.out.println("Hello, " + name + "!");
		
		scanner.close();
		
	}

}
