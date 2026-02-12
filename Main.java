import java.util.Scanner;

// ===== 1. Интерфейс =====
interface IVehicle {
    void drive();
    void refuel();
}

// ===== 2. Нақты транспорттар =====
class Car implements IVehicle {

    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    public void drive() {
        System.out.println("Car " + brand + " " + model + " is driving.");
    }

    public void refuel() {
        System.out.println("Car refueled with " + fuelType);
    }
}

class Motorcycle implements IVehicle {

    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    public void drive() {
        System.out.println("Motorcycle (" + type + ") is driving.");
    }

    public void refuel() {
        System.out.println("Motorcycle " + engineVolume + "cc refueled.");
    }
}

class Truck implements IVehicle {

    private double loadCapacity;
    private int axles;

    public Truck(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    public void drive() {
        System.out.println("Truck with capacity " + loadCapacity + " tons is driving.");
    }

    public void refuel() {
        System.out.println("Truck with " + axles + " axles refueled.");
    }
}

class Bus implements IVehicle {

    private int passengerCount;
    private String route;

    public Bus(int passengerCount, String route) {
        this.passengerCount = passengerCount;
        this.route = route;
    }

    public void drive() {
        System.out.println("Bus on route " + route + " is driving.");
    }

    public void refuel() {
        System.out.println("Bus for " + passengerCount + " passengers refueled.");
    }
}

// ===== 3. Абстрактты фабрика =====
abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

// ===== 4. Нақты фабрикалар =====
class CarFactory extends VehicleFactory {

    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {

    private String type;
    private int engineVolume;

    public MotorcycleFactory(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}

class TruckFactory extends VehicleFactory {

    private double loadCapacity;
    private int axles;

    public TruckFactory(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    public IVehicle createVehicle() {
        return new Truck(loadCapacity, axles);
    }
}

class BusFactory extends VehicleFactory {

    private int passengerCount;
    private String route;

    public BusFactory(int passengerCount, String route) {
        this.passengerCount = passengerCount;
        this.route = route;
    }

    public IVehicle createVehicle() {
        return new Bus(passengerCount, route);
    }
}

// ===== 5. Main =====
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose vehicle type: car / motorcycle / truck / bus");
        String choice = scanner.nextLine();

        VehicleFactory factory = null;

        switch (choice.toLowerCase()) {

            case "car":
                System.out.print("Enter brand: ");
                String brand = scanner.nextLine();

                System.out.print("Enter model: ");
                String model = scanner.nextLine();

                System.out.print("Enter fuel type: ");
                String fuel = scanner.nextLine();

                factory = new CarFactory(brand, model, fuel);
                break;

            case "motorcycle":
                System.out.print("Enter type: ");
                String type = scanner.nextLine();

                System.out.print("Enter engine volume: ");
                int volume = scanner.nextInt();

                factory = new MotorcycleFactory(type, volume);
                break;

            case "truck":
                System.out.print("Enter load capacity: ");
                double capacity = scanner.nextDouble();

                System.out.print("Enter axles: ");
                int axles = scanner.nextInt();

                factory = new TruckFactory(capacity, axles);
                break;

            case "bus":
                System.out.print("Enter passenger count: ");
                int passengers = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter route: ");
                String route = scanner.nextLine();

                factory = new BusFactory(passengers, route);
                break;

            default:
                System.out.println("Invalid type!");
                return;
        }

        IVehicle vehicle = factory.createVehicle();
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}
