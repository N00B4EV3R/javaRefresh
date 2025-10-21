import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
            ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
            vehicles.add(new Car("Diesel"));
            vehicles.add(new Car("Gasoline"));
            vehicles.add(new Vehicle());
            vehicles.add(new ElectricCar());
            vehicles.get(3).start();
        }
    }
