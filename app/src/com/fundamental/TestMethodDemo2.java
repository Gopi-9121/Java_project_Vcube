package com.fundamental;

public class TestMethodDemo2 {
	 
	public static void main (String[] ags) {
		System.out.println("main method started");
		
		addition(10,20,30);
		subtraction(100,50);
		multiplication(5.5f,7.8f);
		division(100,2);
		modulus(98,4);
		System.out.println("main method ended");
		
		
	}
	  static void modulus(int a, int b) {
		  System.out.println("modulus method called");
		  System.out.println("modulus of two numbers : " + a%b);
	  }
	  
    static void division(int a, float b) {
    	System.out.println("division method called");
    	System.out.println("division of two numbers : " + a/b);
    	
    	
    }
    
    static void multiplication(float a, float b) {
    	System.out.println("multiplication method called");
    	System.out.println("multiplication of two numbers : " + a*b);
    	
    	
    }
    static void subtraction(int a, int b) {
    	System.out.println("subtraction method called");
    	System.out.println("subtraction of two numbers : " +( a - b));
    }
    
    static void addition(int a, int b, int c) {
    	System.out.println("addition method called");
    	System.out.println("addition of two numbers : " +( a + b));
    
    	
    }
    
}
