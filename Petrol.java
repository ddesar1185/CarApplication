package com.array.Homework;
import java.util.Scanner;

public class Petrol implements Fuel{
	 private String fuelName;
	 private double petrolPrice;
	
	
	public Petrol() {
		super();
		// TODO Auto-generated constructor stub
		this.fuelName="Petrol";
		this.petrolPrice=93.84;
	}
	
	public Petrol(String fuelName, double petrolPrice) {
		super();
		this.fuelName = "Petrol";
		this.petrolPrice = petrolPrice;
	}
	
	@Override
	public String fuelName() {
	     return "Petrol";
	}

	public void  fuelName(String fuelName) {
		this.fuelName=fuelName;
	}
	public void acceptProperties() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Fuel Name: ");
		this.fuelName=sc.nextLine();
		System.out.println("Enter Diesel Price: ");
		this.petrolPrice=sc.nextDouble();
		
	}
	
	public void printProperties() {
		System.out.println("Fuel Name is: " + fuelName);
		System.out.println("Petrol Price is: "+ petrolPrice + "/ltr");
	}
	
	@Override
	public String toString() {
	        return " FuelName: " + fuelName + ", Petrol Price: " + petrolPrice;
	}
}
