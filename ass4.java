import java.util.Scanner;

public class ass4 {
    interface Rentable {
        double calculateRent(int hours);
    }
    static abstract class Vehicle implements Rentable {
        String type;
        Vehicle(String type) { this.type = type; }
    }
    static class Car extends Vehicle {
        Car() { super("Car"); }
        public double calculateRent(int hours) { return hours * 200; }
    }
    static class Bike extends Vehicle {
        Bike() { super("Bike"); }
        public double calculateRent(int hours) { return hours * 80; }
    }
    static class Truck extends Vehicle {
        Truck() { super("Truck"); }
        public double calculateRent(int hours) { return hours * 500; }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Customer name: ");
        String name = sc.nextLine();
        System.out.print("1.Car 2.Bike 3.Truck: ");
        int ch = sc.nextInt();
        Vehicle v;
        if (ch == 1) v = new Car();
        else if (ch == 2) v = new Bike();
        else if (ch == 3) v = new Truck();
        else { System.out.println("Invalid vehicle"); return; }
        System.out.print("Hours: ");
        int h = sc.nextInt();
        if (h <= 0) { System.out.println("Invalid hours"); return; }
        System.out.printf("--- INVOICE ---%nCustomer: %s%nVehicle: %s%nHours: %d%nRent: Rs %.2f%n", name, v.type, h, v.calculateRent(h));
    }
}

/*
ASSIGNMENT 4 - VEHICLE RENTAL USING INTERFACE
Run: javac ass4.java && java ass4
1. Rentable is an interface: it defines the calculateRent contract.
2. Vehicle is an abstract base class. Car, Bike and Truck inherit it using extends.
3. Each subclass implements the same method with its own hourly rate (overriding).
4. super calls the parent constructor. Interface implementations must be public.
5. Vehicle v can refer to any subclass; Java selects its method at runtime
   (runtime polymorphism). The invoice displays customer, vehicle, hours and rent.
6. Sample hourly rates: Car 200, Bike 80, Truck 500 rupees.
Try: Ana Smith, then 2, then 3. Expected rent: Rs 240.00.
*/
