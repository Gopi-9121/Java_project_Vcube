package com.fundamental;

public class BankAccount {
	int  accountnumber;
	String holdername, mobilenumber, ifscode;
	double balance;
	
	static int accNo = 1001;
	
	
	void setDetails() {
		accountnumber = accNo++;
		holdername = "Gopi";
		mobilenumber ="9121963840";
		ifscode      = "SBIM912196";
		balance     =   1999999;
		
		System.out.println("Account Number: " + accountnumber);
        System.out.println("Holder Name: " + holdername);
        System.out.println("Mobile: " + mobilenumber);
        System.out.println("IFSC:  + ifsccode");
        System.out.println("Balance: " + balance);
    }
		
		
	  void displayDetails() {
	        System.out.println("Account Number:  + accountNumber");
	        System.out.println("Holder Name:  + holderName");
	        System.out.println("Mobile: + mobileNumber");
	        System.out.println("IFSC:  + ifscCode");
	        System.out.println("Balance: " + balance);
	    }

	    public static void main(String[] args) {
	        BankAccount u1 = new BankAccount();
	        BankAccount u2 = new BankAccount();

	        u1.setDetails();

	        u2.setDetails();
	        
	        System.out.println("\nUser 1 Details:");
	        u1.displayDetails();

	        System.out.println("\nUser 2 Details:");
	        u2.displayDetails();
	    }
	
	}
	


