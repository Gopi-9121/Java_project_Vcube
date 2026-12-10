package com.app;

public class Labtask2 {
	static Labtask2 obj = new Labtask2();

	public static void method1() {
		System.out.println("This is method1");
		
		

	}
    public static void method2() {
	System.out.println("This is method2");
	
	

}
    public static void method3() {
    	System.out.println("This is method3");
         method2();
         method1();
    	
    }
    void method4() {
    	System.out.println("This is method4");
    	
    }
    public static void main(String[] args) {
    	System.out.println("main method start");
    	method3();
    	obj.method4();
    	
    	
    	System.out.println("main method ended");
    }
    
}