package BehavioralDesignPatterns;

abstract class Approver {
    protected Approver nextApprover;
    public void setNextApprover(Approver approver) {
        this.nextApprover = approver;
    }
    public abstract void processLeaveDays(int days);
}

class Supervisor extends Approver {

    @Override
    public void processLeaveDays(int days) {
        if (days <= 3) {
            System.out.println("Leave approved..");
        } else if (nextApprover != null) {
            nextApprover.processLeaveDays(days);
        }
    }
}

class Manager extends Approver {

    @Override
    public void processLeaveDays(int days) {
        if (days <= 7) {
            System.out.println("Leave approved..");
        } else if (nextApprover != null) {
            nextApprover.processLeaveDays(days);
        }
    }
}

class Director extends Approver {

    @Override
    public void processLeaveDays(int days) {
        if (days <= 13) {
            System.out.println("Leave Approved..");
        } else if (nextApprover != null) {
            nextApprover.processLeaveDays(days);
        } else {
            System.out.println("Leave request denied. To many Days!");
        }
    }
}

public class ChainOfResponsblityDesignPattern {
    public static void main(String[] args) {
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver director = new Director();

        supervisor.setNextApprover(manager);
        manager.setNextApprover(director);

        supervisor.processLeaveDays(17);
    }
}
