package CreationalDesignPatterns;

interface Vehicle2 {
    void start();
    void stop();
}

interface Bike {
    void ride();
}

// Honda Products
class Honda implements Vehicle2 {

    @Override
    public void start() {
        System.out.println("Honda Car Started");
    }

    @Override
    public void stop() {
        System.out.println("Honda Car Stopped");
    }
}

class HondaBike implements Bike {

    @Override
    public void ride() {
        System.out.println("Honda Bike Riding");
    }
}

// BMW Product
class Bmw implements Vehicle2 {

    @Override
    public void start() {
        System.out.println("BMW Car Started");
    }

    @Override
    public void stop() {
        System.out.println("BMW Car Stopped");
    }
}

// Separate Factory Interfaces
interface CarFactory {
    Vehicle2 createVehicle();
}

interface BikeFactory {
    Bike createBike();
}

// Honda supports both
class HondaFactory implements CarFactory, BikeFactory {

    @Override
    public Vehicle2 createVehicle() {
        return new Honda();
    }

    @Override
    public Bike createBike() {
        return new HondaBike();
    }
}

// BMW supports only cars
class BmwFactory implements CarFactory {

    @Override
    public Vehicle2 createVehicle() {
        return new Bmw();
    }
}

public class AbstractFactoryPattern {

    public static void main(String[] args) {

        HondaFactory hondaFactory = new HondaFactory();

        Vehicle2 hondaCar = hondaFactory.createVehicle();
        Bike hondaBike = hondaFactory.createBike();

        hondaCar.start();
        hondaBike.ride();

        System.out.println("----------------");

        BmwFactory bmwFactory = new BmwFactory();

        Vehicle2 bmwCar = bmwFactory.createVehicle();

        bmwCar.start();
    }
}