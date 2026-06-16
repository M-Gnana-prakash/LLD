package SOLID;

interface Printer1 {
    void print();
}

interface Scanner {
    void scan();
}

interface Fax {
    void fax();
}

class BasicPrinter1 implements Printer1 {

    @Override
    public void print() {
        // Print
    }
}

class AllInOnePrinter1 implements Printer1, Scanner, Fax {

    @Override
    public void fax() {
        // Fax
    }

    @Override
    public void print() {
        // Print
    }

    @Override
    public void scan() {
        // Scan
    }
}

public class ISPWithoutViolation {
    public static void main(String[] args) {
        // 1. All-in-One machine instance
        AllInOnePrinter1 heavyDutyMachine = new AllInOnePrinter1();

        // 2. Client demands a printing device ONLY
        Printer1 deskPrinter = new BasicPrinter1();
        Printer1 secondaryPrinter = heavyDutyMachine; // Totally legal!

        // 3. Client demands scanning capabilities ONLY
        Scanner officeScanner = heavyDutyMachine; // Restricts visibility to .scan() only

        // Execution safely isolated by architectural contract types
        deskPrinter.print();
        secondaryPrinter.print();
        officeScanner.scan();

        // officeScanner.print(); // Compile error! Prevents clients from calling illegal actions.
    }
}
