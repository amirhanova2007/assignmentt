public class Truck extends Vehicle {

    public Truck(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck stopped");
    }
}

