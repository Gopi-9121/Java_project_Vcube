package com.app;

public class Garbage {

	   @Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Garbage e1 = new Garbage();
		Garbage e2 = new Garbage();
		Garbage e3 = new Garbage();
		
//     address of the object
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
		
// nullifying the object		
    e2=null;
    
    System.out.println(e2);
    
    
    // re-assiging the object
    e1=e3;
    
    
    System.gc();
    
    
	
	System.out.println(e1);
	System.out.println(e2);
	System.out.println(e3);

    
    
    System.out.println("main method ended");
    
    

	}

}
