package com.fundamental;

public class TestmethodsDemo1 {
	
	static int org_id =555;
	static String org_name = "Vcube";
	
	int emp_id;
	String emp_name;
	
	public static void main(String[] args) {
		
		double  employee_salary = 10000000.00;
		String desingnation = "associte software";
		
		
		int org_id = 666;
		String org_name = "vss ";
		
		System.out.println("organization name : + org_name");
		System.out.println("organization id : + org_id");
		
		System.out.println("organization name : + TestmethodDemo1.org_name");
		System.out.println("organization id : + TestmethodDemo1.org_id");
		
		
		TestmethodsDemo1 emp1 = new TestmethodsDemo1();
		 
		System.out.println("org id : "+ emp1.org_id);
		System.out.println("org name : "+ emp1.org_name);
		
		System.out.println("----------static data, don't access by using object reference variable----------------------------");
		TestmethodsDemo1 emp2 = null;
		System.out.println("Org ID : " + emp2.org_id);
		System.out.println("Org ID : " + emp2.org_name);
		
		System.out.println("--------------------------------------");
		
		
		emp1.emp_id = 101;
		emp1.emp_name = "Rahul";
		System.out.println("Employee ID : " + emp1.emp_id);
		System.out.println("Employee Name :  " + emp1.emp_name);

		
		
		
	}
	
	
	

}
