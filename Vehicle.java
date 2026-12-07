package com.array.Homework;
import java.util.Scanner;


public abstract class Vehicle {
	private String brandName;
	private String vehicleModel;
	private int vehicleSeat;
	private String fuelType;
	
	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Vehicle(String brandName, String vehicleModel, int vehicleSeat, String fuelType) {
		super();
		setBrandName(brandName);
		setVehicleModel(vehicleModel);
		setVehicleSeat(vehicleSeat);
		setFuelType(fuelType);
	}

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public String getVehicleModel() {
		return vehicleModel;
	}

	public void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}

	public int getVehicleSeat() {
		return vehicleSeat;
	}

	public void setVehicleSeat(int vehicleSeat) {
		this.vehicleSeat = vehicleSeat;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	
	
	public abstract void acceptProperties();

    public abstract void showProperties();
	

}
     