package Cat1sectionB;

public class Car extends Vehicle {
    String fuelType;

    // Constructor initializing all fields including those from Vehicle
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // calls the Vehicle constructor
        this.fuelType = fuelType;
    }

    // Overriding displayDetails to also print fuelType
    @Override
    public void displayDetails() {
        super.displayDetails(); // calls Vehicle's displayDetails
        System.out.println("Fuel Type: " + fuelType);
    }
}
