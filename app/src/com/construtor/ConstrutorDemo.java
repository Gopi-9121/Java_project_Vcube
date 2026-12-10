package com.construtor;

public class ConstrutorDemo {
	
	 
	    String title;
	    String author;
	    double price;

	    // Parameter names match the instance variable names
	    ConstrutorDemo  (String title,String author, double price) {
	        this.title = title;
	        this.author = author;
	        this.price = price;
	       
	    }

	    void display() {
	    	System.out.println("-------------------------------");
	        System.out.println("Title: " + title);
	        System.out.println("author: " + author);
	        System.out.println("Price: " + price);
	       
	    }

	    public static void main(String[] args) {
	    	
	    	
	    	ConstrutorDemo   c = new ConstrutorDemo ("The Hobbit","J. R. R. Tolkien",99 );
	    	
	    	ConstrutorDemo   c1= new ConstrutorDemo ("my book","George Orwell", 22.06);
	    
	        c.display();
	        c1.display();
	    }
	}