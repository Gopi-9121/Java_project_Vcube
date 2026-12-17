package com.construtor;

import java.util.Scanner;

public class SwapNumbers {
	public static void main(String[] args) {
	 Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the first number: ");
     int first = scanner.nextInt();

     System.out.print("Enter the second number: ");
		 int second = scanner.nextInt();
       System.out.println("Before swapping: first = " + first + ", second = " + second);

		        int temp = first;
		        first = second;
		        second = temp;

		        System.out.println("After swapping: first = " + first + ", second = " + second);

		        scanner.close();
		    }
		

}


