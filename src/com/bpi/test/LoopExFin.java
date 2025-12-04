package com.bpi.test;
import java.util.Scanner;

public class LoopExFin {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int sum =0;

		for (int i = 0 ; i <= 50; i++) { //start for loop
			 sum += i;
		} //end for loop
		
		System.out.println("Sum = " + sum); //Displays the sum of 1 to 50

		scanner.close();
	}

}
