package SOLID;

interface Vehicle1 {
    void move();
}

interface EngineVehicle extends Vehicle1{
    void startEngine();
}

class Car1 implements EngineVehicle{

    @Override
    public void startEngine() {
        // Engine Started
    }

    @Override
    public void move() {
        // Vehicle Moved
    }
}

class Cycle implements Vehicle1 {

    @Override
    public void move() {
        // Vehicle Moved
    }
}

class Cart implements Vehicle1 {
    @Override
    public void move() {
        // Vehicle Moved
    }
}

public class LISPWithoutViolation {
    public static void main(String[] args) {
        EngineVehicle car = new Car1();
        Vehicle1 cycle = new Cycle();
        Vehicle1 cart = new Cart();

        car.startEngine();
        car.move();

        cycle.move();

        cart.move();
    }
}
