package CreationalDesignPatterns;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Vehicle1 {
    void start();
    void stop();
}

class Car1 implements Vehicle1 {

    @Override
    public void start() {
        System.out.println("Car started...");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped...");
    }
}

class Truck1 implements Vehicle1 {

    @Override
    public void start() {
        System.out.println("Truck started..");
    }

    @Override
    public void stop() {
        System.out.println("Truck stopped..");
    }
}

class VehicleFactory {
    public static final Map<String, Supplier<Vehicle1>> vehicles = new HashMap<>();
    static {
        vehicles.put("car", Car1::new);
        vehicles.put("truck", Truck1::new);
    }

    public static Vehicle1 getVehicle(String vehicle) {
        Supplier<Vehicle1> supplier = vehicles.get(vehicle.toLowerCase());

        if (supplier == null) {
            throw new IllegalArgumentException("Vehicle not Found :" + vehicle);
        }

        return supplier.get();
    }

    public static void registerVehicle(String vehicle, Supplier<Vehicle1> supplier) {
        vehicles.put(vehicle.toLowerCase(), supplier);
    }
}

public class FactoryPatternWithoutViolation {
    public static void main(String[] args) {
        Vehicle1 car = VehicleFactory.getVehicle("car");
        Vehicle1 truck = VehicleFactory.getVehicle("truck");

        car.start();
        car.stop();

        truck.start();
        truck.stop();
    }
}
