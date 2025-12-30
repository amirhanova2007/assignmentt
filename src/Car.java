public class Car extends Vehicle {

    public Car(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void startEngine() {
        System.out.println("Car started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car stopped");
    }
}
