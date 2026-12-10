package com.fundamental;

public class Employe {
     int  Employe_id;
    String EmployeName, Departmentname, mobilenumber;
    double Basesalary;
    double Totalsalary;
     int Age;
     String Active;
     String Gender;
     double Bounce;
       
     
  static    void setDetails () {
    	Employe t = new Employe ();
    	t.Employe_id = 10011;
    	t.EmployeName = " Gopi";
    	t.Departmentname = "cse";
    	t.mobilenumber = "9121963840";
    	t.Basesalary  =  25000;
    	t.Totalsalary = 100000;
    	t.Age   = 22;
    	t.Active = "Yes or no";
    	t.Gender = "male";
    	t.Bounce = 10000;
    	 t.display();
    	
    	Employe t1 = new Employe ();
    	t1.Employe_id = 10012;
    	t1.EmployeName = " vijay";
    	t1.Departmentname = "cse";
    	t1.mobilenumber = "91219638678";
    	t1.Basesalary  =  23000;
    	t1.Totalsalary = 1000000;
    	t1.Age   = 23;
    	t1.Active = "Yes or no";
    	t1.Gender = "male";
    	t1.Bounce = 100000;
    	t1.display();
    	
    	Employe t2 = new Employe ();
    	t2.Employe_id = 10013;
    	t2.EmployeName = " Faizul";
    	t2.Departmentname = "cse";
    	t2.mobilenumber = "9121963437";
    	t2.Basesalary  =  21000.0;
    	t2.Totalsalary = 1000000.0;
    	t2.Age   = 25;
    	t2.Active = "Yes or no";
    	t2.Gender = "male";
    	t2.Bounce = 20000;
     	t2.display();
    	
  }
     void display() {
    	 System.out.println(Employe_id );
    	 System.out.println(EmployeName );
    	 System.out.println(Departmentname);
    	 System.out.println(mobilenumber);
    	 System.out.println(Basesalary);
    	 System.out.println(Totalsalary);
    	 System.out.println(Age);
    	 System.out.println(Active);
    	 System.out.println(add());
     }
    double add() {
    	
    	
    	return(Basesalary+Bounce);
    	
    	
    }
	public static void main(String[] args) {
		setDetails();
		

	}

}
