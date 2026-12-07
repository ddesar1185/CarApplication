package com.array.Homework;

import java.util.Scanner;

public class ApplicationStart {

	public ApplicationStart() {

	}

	public void startApplication() {

		Scanner sc = new Scanner(System.in);

		AddCars car = new AddCars();

		int choice;

		do {
			System.out.println("Enter 1 For Add a Car.");
			System.out.println("Enter 2 For Search a Car.");
			System.out.println("Enter 3 For Delete a Car.");
			System.out.println("Enter 4 For Update a Car Details.");
			System.out.println("Enter 5 For Show All Car Details.");
			System.out.println("Enter 6 For Exit the Programme.");

			System.out.print("Enter Your Choice: ");
			choice = sc.nextInt();

			sc.nextLine();

			switch (choice) {

			case 1:
				car.addingCars();
				break;
			case 2:
				System.out.print("Enter Fuel Type: ");
				String fuelType = sc.nextLine();

				car.searchCar(fuelType);
				break;

			case 3:
				System.out.print("Enter Fuel Type: ");
				fuelType = sc.nextLine();
				
				System.out.print("Enter Car Price: ");
				double price = sc.nextDouble();

				car.deleteCar(fuelType,price);
				System.out.println();
				break;

			case 4:
				System.out.print("Enter Fuel Type: ");
				fuelType = sc.nextLine();

				System.out.print("Enter New Car Price: ");
				double carprice = sc.nextDouble();

				car.updateCarDetails(fuelType, carprice);
				break;

			case 5:
				car.sortCarByPrice();
				car.printCars();
				break;

			case 6:
				System.out.println("Thank You! Programme Exited.");
				break;

			default:
				System.out.println("Enter Valid Choice!");
			}

		} while (choice != 6);

	}

}
