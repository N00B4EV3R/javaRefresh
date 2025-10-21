public class Truck extends Vehicle {
    public Truck() {}

    @Override
    public void start() {
        System.out.println("Truck started");
    }
    @Override
    public void stop() {
        System.out.println("Truck stopped");
    }
}
