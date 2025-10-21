
public class Main {
    public static void main(String[] args) {
            Car car1 = new Car("Mercedes",2019,45000);
            Car car2 = new Car("Ford",2007,5000);
            Car car3 = new Car("BMW",2023,50000);
            System.out.println(car1.getDetails());
            System.out.println(car3.getDetails());
            car1.discout(20);
            System.out.println(car1.getDetails());
        }
    }
