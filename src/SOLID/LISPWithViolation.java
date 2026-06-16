package SOLID;

class Vehicle {
    public void startEngine() {
        // Engine Started
    }
}

class Car extends Vehicle {
    @Override
    public void startEngine() {
        // Engine Started
    }
}

class Bicycle extends Vehicle {
    @Override
    public void startEngine() {
        // Cannot Engine start because cycle doesn't have engine
        throw new UnsupportedOperationException("Cycle Doesn't have Engine");
    }
}

public class LISPWithViolation {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();

        car.startEngine();

        try {
            bicycle.startEngine();
        } catch (UnsupportedOperationException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
