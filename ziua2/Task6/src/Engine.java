public class Engine {
    double power;

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }
    Engine(double power) {
        this.power = power;
    }
    Engine() {}

    public void startEngine(){
        System.out.println("Engine is starting...");
    }
}
