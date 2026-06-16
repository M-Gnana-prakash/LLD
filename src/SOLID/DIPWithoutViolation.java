package SOLID;

interface Keyboard {
    void connect();
}

class WiredKeyboard1 implements Keyboard {
    public void connect() {
        System.out.println("Wired keyboard connected");
    }
}

class WirelessKeyboard implements Keyboard {
    public void connect() {
        System.out.println("Wireless keyboard connected");
    }
}

class Computer1 {
    private Keyboard keyboard;

    public Computer1(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public void start() {
        keyboard.connect();
    }
}

public class DIPWithoutViolation {
    public static void main(String[] args) {
        Keyboard wired = new WiredKeyboard1();
        Computer1 pc1 = new Computer1(wired);
        pc1.start();

        Keyboard wireless = new WirelessKeyboard();
        Computer1 pc2 = new Computer1(wireless);
        pc2.start();
    }
}
