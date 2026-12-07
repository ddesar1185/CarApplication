package com.array.Homework;
import java.util.Scanner;

public class Car implements Comparable<Car>{
	private String modelName;
	private String carColour;
	private String carFuelType;
	private int carTopSpeed;
	private double carPrice;
	
	
	
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Car(String carFuelType ) {
		super();
		// TODO Auto-generated constructor stub

	}
	public Car(String modelName, String carColour, String carFuelType, int carTopSpeed, double carPrice) {
		super();
		this.modelName = modelName;
		this.carColour = carColour;
		this.carFuelType = carFuelType;
		this.carTopSpeed = carTopSpeed;
		this.carPrice = carPrice;
	}
	public String getModelName() {
		return modelName;
	}
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	public String getCarColour() {
		return carColour;
	}
	public void setCarColour(String carColour) {
		this.carColour = carColour;
	}
	public String getCarFuelType() {
		return carFuelType;
	}
	public void setCarFuelType(String carFuelType) {
		this.carFuelType = carFuelType;
	}
	public int getCarTopSpeed() {
		return carTopSpeed;
	}
	public void setCarTopSpeed(int carTopSpeed) {
		this.carTopSpeed = carTopSpeed;
	}
	public double getCarPrice() {
		return carPrice;
	}
	public void setCarPrice(double carPrice) {
		this.carPrice = carPrice;
	}
	public void acceptProperties() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Car Model Name:-");
		setModelName(sc.nextLine());
		System.out.println("Enter Car Colour: ");
		setCarColour(sc.nextLine());
		System.out.println("Enter Car Fuel Type: ");
		setCarFuelType(sc.nextLine());
		System.out.println("Enter Car Top Speed: ");
		setCarTopSpeed(sc.nextInt());
		System.out.println("Enter Car Price: ");
		setCarPrice(sc.nextDouble());
		
		
		System.out.println("Car acceptProperties executed.");
		System.out.println();
	}
	public void printProperties() {
		System.out.println("Car Model Name: " + getModelName());
		System.out.println("Car Colour is: "+ getCarColour());
		System.out.println("Car Fuel Type: " + getCarFuelType());
		System.out.println("Car Top speed: "+ getCarTopSpeed());
		
		System.out.println("Car printProperties executed.");
		System.out.println();
	}
	
	@Override
	public int compareTo(Car obj) {
		Car car = new Car();
		return Double.compare(car.getCarPrice(),obj.getCarPrice());
	}
	
	@Override
	public String toString() {
	    return "Car Name: " +	getModelName()
	                + ", Fuel: " + getCarFuelType()
	                + ", Price: " + getCarPrice();
	 }
	

}
