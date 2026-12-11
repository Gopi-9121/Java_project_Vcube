package com.fundamental;

public class Construtor {
	
	
	String enpname = null;
	double empsal = 0;
	
	static String companynane = "IBM";
	
	Construtor(){
		System.out.println("no arg constutor");
	}
	
	Construtor(String empname, double  empsal) {
		
		System.out.println("two arg construtor");
		String name = empname;
		double sal = empsal;		
		 
		
		this.enpname = empname;
		this.empsal = empsal;
		
	}
	

	public static void main(String[] args) {
		
		System.out.println("main method started");
		
		Construtor c = new Construtor();
		c.disply();
		
		Construtor c1 =  new Construtor("gopi" ,150000.00);
		c1.disply();
		

       System.out.println("main method ended");
	}
	
	void disply() {
		System.out.println("companyname" );
		System.out.println("empname");
		System.out.println("empsal");
		
		
		
		System.out.println(".....................");
		
	}
	

}
