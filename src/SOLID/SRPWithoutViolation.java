package SOLID;

class Baker1 {
    public void bakeFood() {
        System.out.println("Bake food..");
    }
}

class OrderSupplier {
    public void orderSupplies() {
        System.out.println("Order supplied..");
    }
}

class Server {
    public void serveFood() {
        System.out.println("Serve Food..");
    }
}

class InventoryManager {
    public void manageInventory() {
        System.out.println("Manage Inventory..");
    }
}

public class SRPWithoutViolation {
    public static void main(String[] args) {
        Baker1 baker = new Baker1();
        baker.bakeFood();

        OrderSupplier supplier = new OrderSupplier();
        supplier.orderSupplies();

        InventoryManager manager = new InventoryManager();
        manager.manageInventory();

        Server server = new Server();
        server.serveFood();
    }
}
