package com.app;

public class Labtaks3 {
	
 static	Labtaks3 obj = new Labtaks3();
	

	void  method1() {
		System.out.println("this method1 calling");
		
	}
	
	
	void method2(){
		System.out.println("this method2 calling");
	}
	
	
	static void method3() {
		System.out.println("static method1 calling");
	 obj.method2();
	 obj.method1();
	}

	public static void main(String[] args) {
		
		System.out.println("static method2 calling");
		method3();
	}

}
