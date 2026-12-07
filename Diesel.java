package com.array.Homework;

import java.util.Scanner;

public class Diesel implements Fuel {
	String fuelName;
	double dieselPrice;
	
	
	public Diesel() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Diesel(String fuelName, double deiselPrice) {
		super();
		this.fuelName = fuelName;
		this.dieselPrice = deiselPrice;
	}
	
	@Override
	public String fuelName() {
	    return "Diesel";
	}

	
	public void acceptProperties() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Fuel Name: ");
		this.fuelName=sc.nextLine();
		System.out.println("Enter Diesel Price: ");
		this.dieselPrice=sc.nextDouble();
	}
	
	public void printProperties() {
		System.out.println("Fuel Name is: " + fuelName);
		System.out.println("Petrol Price is: "+ dieselPrice + "/ltr");
	}
	
	@Override
	public String toString() {
	        return " FuelName: " + fuelName + ", Diesel Price: " + dieselPrice;
	}
}
