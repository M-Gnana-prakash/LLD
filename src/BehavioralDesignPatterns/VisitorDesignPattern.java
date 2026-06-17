package BehavioralDesignPatterns;

interface Visitor {
    void visit(ChildPatient childPatient);
    void visit(AdultPatient adultPatient);
    void visit(SeniorPatient seniorPatient);
}

interface Patient {
    void accept(Visitor visitor);
}

class ChildPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class AdultPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class SeniorPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class DiagnosisVisitor implements Visitor {

    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Check up child patient : DiagnosisVisitor");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Check up Adult patient : DiagnosisVisitor");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Check up Senior patient : DiagnosisVisitor");
    }
}

class BillingVisitor implements Visitor {

    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Check up child patient : BillingVisitor");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Check up adult patient : BillingVisitor");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Check up senior patient : BillingVisitor");
    }
}

public class VisitorDesignPattern {
    public static void main(String[] args) {
        Visitor diagnosisVisitor = new DiagnosisVisitor();
        Visitor billingVisitor = new BillingVisitor();

        Patient[] patients = {
                new ChildPatient(),
                new AdultPatient(),
                new SeniorPatient()
        };

        for (Patient patient : patients) {
            patient.accept(diagnosisVisitor);
            patient.accept(billingVisitor);
        }
    }
}
