package com.construtor;

public class Employee {
	
	String name;
	double salary;
	
	Employee(String name,double salary){
		this.name = name;
		this.salary = salary;
		System.out.println("two -arg constructor");
		
	}
	
	Employee(String name){
	this.name=name;	
	System.out.println("one -arg constructoe");
	}
	

	public static void main(String[] args) {
		Employee e = new  Employee("vijay");
		Employee e1 = new Employee("gopi",20000);
		
		
		
		e.dispaly();
		e1.dispaly();

	}
	
	
	 void dispaly() {
		 System.out.println("---------------------------");
		 System.out.println("name :" + name);
		 System.out.println("salary:" + salary); 
	 }
}
