package com.fundamental;

public class GST {

		long balance = 500000L;
		int Mobileprice = 15000;
		float GST  =   18.5f;
		double discount = 12.5;
		 
		void main(String[] args) {
			 
			double gstAmount = (Mobileprice * GST)/100;
			double discountAmount = (Mobileprice* discount)/100;
			double finalprice = Mobileprice + gstAmount - discountAmount;
			double currentbalance = balance - finalprice;
			

			System.out.println("Izitial Bank Balance :" + balance);
			System.out.println("Mobile Price :"+ Mobileprice);
			System.out.println("GST Amount :" + gstAmount);
			System.out.println("Discount :"+ discountAmount);
			System.out.println("Final Price :"+ finalprice);
			System.out.println("Current Bank Balance :"+ currentbalance);
		
	
	
		
	
		
		

	}

}
