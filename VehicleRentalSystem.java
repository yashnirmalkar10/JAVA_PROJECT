class Vehicle {
    String vehicleNumber;
    String brand;
    double rentPerDay;
 Vehicle(String vehicleNumber, String brand, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }
 double calculateRent(int days) {
        return rentPerDay * days;
    }
}
class Car extends Vehicle {

    Car(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }
 @Override
    double calculateRent(int days) {
        return rentPerDay * days + 300; 
    }
}
class Bike extends Vehicle {
Bike(String vehicleNumber, String brand, double rentPerDay) {
        super(vehicleNumber, brand, rentPerDay);
    }
 @Override
    double calculateRent(int days) {
        return rentPerDay * days;
    }
}
public class VehicleRentalSystem {
    public static void main(String[] args) {
 Vehicle v1 = new Car("C101", "Honda City", 900);
        Vehicle v2 = new Bike("B101", "Hero Splendor", 300);

        System.out.println("Car Rent for 3 days: " + v1.calculateRent(3));
        System.out.println("Bike Rent for 3 days: " + v2.calculateRent(3));
    }
}
