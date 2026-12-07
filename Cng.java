
package com.array.Homework;

import java.util.Scanner;

public class Cng implements Fuel{
	String fuelName;
	 double cngPrice;
	
	
	public Cng() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Cng(String fuelName, double petrolPrice) {
		super();
		this.fuelName = fuelName;
		this.cngPrice = petrolPrice;
	}

	 @Override
	 public String fuelName() {
	        return "CNG";
	 }
	public void acceptProperties() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Fuel Name: ");
		this.fuelName=sc.nextLine();
		System.out.println("Enter Cng Price: ");
		this.cngPrice=sc.nextDouble();
	}
	
	public void printProperties() {
		System.out.println("Fuel Name is: " + fuelName);
		System.out.println("Cng Price is: "+ cngPrice + "/ltr");
	}
	
	@Override
	public String toString() {
	        return " FuelName: " + fuelName + ", Cng Price: " + cngPrice;
	}

	

}
