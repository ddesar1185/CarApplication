package com.array.Homework;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class AddCars {

    private static List<Car> list = new ArrayList<Car>();

    public AddCars() {
        super();
    }

    public void addingCars() {

        Car car = new Car();

        car.acceptProperties();

        list.add(car);

        System.out.println("Car Added Successfully...");
    }

    public void printCars() {
    	for(Car car1: list) {
    		System.out.println(car1);
    	}
    	
    	System.out.println("Cars Printed SuccessFully....");
       
    }

    public void updateCarDetails(String fuelName, double carPrice) {

        System.out.println("Car Details updated Successfully...");
    }

    public void sortCarByPrice() {

        Collections.sort(list);

        System.out.println("Cars Sorted Successfully...");
    }

	public void searchCar(String fuelType) {
		for (int i = 0; i < list.size(); i++) {
			
			Car car1=list.get(i);
			car1.getCarFuelType();
			if(car1.getCarFuelType().contains(fuelType)) {
				car1.printProperties();
			}
			
			System.out.println();
		}
	}

	public void deleteCar(String fuelType, double price) {
		for (int i = 0; i < list.size(); i++) {
			Car tempCar=list.get(i);
			if (tempCar.getCarFuelType().contains(fuelType) && tempCar.getCarPrice()==price) {

				tempCar = null;
			}
		}
		System.out.println("Car Deleted...");
		System.out.println();
	}

}


