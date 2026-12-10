package com.app;

public class Methodcalling {

	public static void method1() {
		System.out.println(" This is method1");
		

	}
	public static void method2() {
		System.out.println(" This is method2");

}
	public static void method3() {
		System.out.println(" This is method3");
		 method1();
		 method2();
	}
	public static void method4() {
		System.out.print(" This is method4");
	}
	public static void main(String[]args) {
		System.out.println(" main method started");
		 method1();
		 method3();
		 System.out.println(" main method ended");
	}
	
}
	

