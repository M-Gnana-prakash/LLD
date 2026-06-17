package CreationalDesignPatterns;

interface Vehicle {
    void start();
    void stop();
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car started...");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped...");
    }
}

class Truck implements Vehicle {

    @Override
    public void start() {
        System.out.println("Truck started..");
    }

    @Override
    public void stop() {
        System.out.println("Truck stopped..");
    }
}

public class FactoryPatternWithViolation {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle truck = new Truck();

        car.start();
        car.stop();

        truck.start();
        truck.stop();
    }
}
