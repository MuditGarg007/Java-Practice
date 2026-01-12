abstract class Vehicle {
    abstract double calculateRent(int days);
}

class Car extends Vehicle {
    @Override
    double calculateRent(int days) {
        return days * 50.0; 
    }
}

class Bike extends Vehicle {
    @Override
    double calculateRent(int days) {
        return days * 20.0; 
    }
}

public class Question15 {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        int carDays = 3;
        System.out.println("Rent for Car for " + carDays + " days: $" + v1.calculateRent(carDays));

        Vehicle v2 = new Bike();
        int bikeDays = 5;
        System.out.println("Rent for Bike for " + bikeDays + " days: $" + v2.calculateRent(bikeDays));
    }
}