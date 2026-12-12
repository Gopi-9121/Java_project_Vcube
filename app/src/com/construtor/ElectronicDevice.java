package com.construtor;

//Parent or Super or Base 
public class ElectronicDevice {
	String brand;
	String colour;
	double price;

	public static void main(String[] args) {
		System.out.println("product1 class main method started");

		Mobile m1 = new Mobile();
		m1.Mobileinfo();

		System.out.println("product1 class main method ended");
	}

}

//Child or Sub or Derived 

class Mobile extends ElectronicDevice {
	String brand = "vivo";
	String colour = "blue";
	double price = 30000;

	public static void main(String[] args) {

		System.out.println("mobile main method started");

		Mobile m1 = new Mobile();
		m1.Mobileinfo();

		System.out.println("mobile main method ended");

	}

	void Mobileinfo() {

		System.out.println("------------------------------------");
		System.out.println("Mobilename:" + super.brand);
		System.out.println("colour:" + super.colour);
		System.out.println("price:" + super.price);
		System.out.println("------------------child------------------");
		System.out.println("Mobilename:" + this.brand);
		System.out.println("colour:" + this.colour);
		System.out.println("price:" + this.price);
	}
}
