package BehavioralDesignPatterns;

interface TrafficLightState {
    void next(TrafficLightContext context);
    String getColor();
}

class RedLightSate implements TrafficLightState {
    public static final RedLightSate INSTANCE = new RedLightSate();

    private RedLightSate() {}
    public static RedLightSate getInstance() {return INSTANCE;}

    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Moved To next state Red to yellow..");
        context.setCurrentState(YellowLightState.getInstance());
    }

    @Override
    public String getColor() {
        return "RED";
    }
}

class YellowLightState implements TrafficLightState {
    public static final YellowLightState INSTANCE = new YellowLightState();

    private YellowLightState() {}
    public static YellowLightState getInstance() {return INSTANCE;}
    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Moved To next state Yellow to Green..");
        context.setCurrentState(GreenLightState.getInstance());
    }

    @Override
    public String getColor() {
        return "YELLOW";
    }
}

class GreenLightState implements TrafficLightState {
    public static final GreenLightState INSTANCE = new GreenLightState();

    private GreenLightState() {}
    public static GreenLightState getInstance() {return INSTANCE;}
    @Override
    public void next(TrafficLightContext context) {
        System.out.println("Moved To next state Yellow to Red..");
        context.setCurrentState(RedLightSate.getInstance());
    }

    @Override
    public String getColor() {
        return "GREEN";
    }
}

class TrafficLightContext {
    private TrafficLightState currentState;

    public TrafficLightContext() {
        currentState = RedLightSate.getInstance();
    }

    public void next() {
        currentState.next(this);
    }

    public void setCurrentState(TrafficLightState state) {
        this.currentState = state;
    }

    public String  getColor() {
        return currentState.getColor();
    }
}

public class StateDesignPattern {
    public static void main(String[] args) {
        TrafficLightContext context = new TrafficLightContext();
        System.out.println(context.getColor());
        context.next();
        System.out.println(context.getColor());
        context.next();
        System.out.println(context.getColor());
        context.next();
    }
}
