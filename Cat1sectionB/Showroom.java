package Cat1sectionB;

import java.util.Scanner;

public class Showroom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for car details
        System.out.print("Enter Brand: ");
        String brand = input.nextLine();

        System.out.print("Enter Model: ");
        String model = input.nextLine();

        System.out.print("Enter Year: ");
        int year = Integer.parseInt(input.nextLine());

        System.out.print("Enter Fuel Type: ");
        String fuelType = input.nextLine();

        // Instantiate a Car object with user-provided data
        Car car = new Car(brand, model, year, fuelType);

        // Display the car details
        System.out.println("\n--- Car Details ---");
        car.displayDetails();

        input.close();
    }
}



