package com.construtor;

//COPY CONSTRUCTOOR
public class Productdemo {
	String productname;
	String colour;
	double price;

	Productdemo(String productname, String colour, double price) {
		this.productname = productname;
		this.colour = colour;
		this.price = price;

	}

	public Productdemo(Productdemo p2) {
		this.productname = p2.productname;
		this.colour = p2.colour;
		this.price = p2.price;

	}

	public static void main(String[] args) {
		Productdemo p1 = new Productdemo("bike", "blue", 10000000);
		Productdemo p2 = new Productdemo(p1);

		System.out.println("this product is bike");
		System.out.println("----------------------------");

		p1.display();
		p2.display();

	}

	void display() {

		System.out.println("productname:" + productname);
		System.out.println("colour:" + colour);
		System.out.println("price:" + price);

	}

}
