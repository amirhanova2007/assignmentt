public class Main {

    public static void main(String[] args) {

        Driver d1 = new Driver("Alex");

        Vehicle[] vehicles = {
                new Car("Toyota", 2022),
                new Motorcycle("Yamaha", 2020),
                new Truck("Volvo", 2019)
        };

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            d1.displayDriver();
            v.stopEngine();
            System.out.println("-----");
        }
    }
}
