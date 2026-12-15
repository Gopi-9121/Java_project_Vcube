package com.construtor;

public class Employeesalary {

	static int empid = 1;

	{
		empid++;
	}

	String name;
	double salary;

	Employeesalary(int empid, String name, double salary) {
		this.empid = empid;
		this.name = name;
		this.salary = salary;

	}

	Employeesalary(Employeesalary e1) {
		this.empid = e1.empid;
		this.name =e1. name;
		this.salary =e1. salary;
	}

	public static void main(String[] args) {
		Employeesalary e1 = new Employeesalary(101, "gopi", 5000000.00);
		
		
      System.out.println("******************************************");
      System.out.println("------------Employee Detiles-----------------");
		e1.display();
		Employeesalary e2 = new Employeesalary (e1); 
		 System.out.println("*****************************************");
		 System.out.println("------------Copy Employee Detiles-----------------");
		e2.display();
	}

	void display() {
		System.out.println("empid:" + empid);
		System.out.println("name:" + name);
		System.out.println("salary:" + salary);
		 System.out.println("*******************************************");
	}
}
