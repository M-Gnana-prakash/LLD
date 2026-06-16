package SOLID;

interface Printer {
    void print();
    void scan();
    void fax();
}

class AllInOnePrinter implements Printer {

    @Override
    public void print() {
        // Print
    }

    @Override
    public void scan() {
        // Scan
    }

    @Override
    public void fax() {
        // Fax
    }
}

class BasicPrinter implements Printer {

    @Override
    public void print() {
        // Print
    }

    @Override
    public void scan() {
        // Problem: Basic printer cannot able to scan
        throw new UnsupportedOperationException("Problem: Basic printer cannot able to scan");
    }

    @Override
    public void fax() {
        // Problem: Basic printer cannot able to fax
        throw new UnsupportedOperationException("Problem: Basic printer cannot able to fax");
    }
}

public class ISPWithViolation {
    public static void main(String[] args) {
        Printer allInOnePrinter = new AllInOnePrinter();
        Printer basicPrinter = new BasicPrinter();

        allInOnePrinter.print();
        allInOnePrinter.scan();
        allInOnePrinter.fax();

        basicPrinter.print();

        try {
            basicPrinter.scan();
            basicPrinter.fax();
        } catch (UnsupportedOperationException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
