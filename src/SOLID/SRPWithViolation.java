package SOLID;

class Baker {
    public void bakeFood() {
        System.out.println("Bake food..");
    }

    public void serveFood() {
        System.out.println("Serve Food..");
    }

    public void manageInventory() {
        System.out.println("Manage Inventory..");
    }

    public void orderSupplies() {
        System.out.println("Order supplied..");
    }
}

public class SRPWithViolation {
    public static void main(String[] args) {
        Baker baker = new Baker();
        baker.bakeFood();
        baker.serveFood();
        baker.manageInventory();
        baker.manageInventory();
    }
}
