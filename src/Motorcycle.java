public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle stopped");
    }
}
