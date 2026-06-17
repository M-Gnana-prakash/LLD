package BehavioralDesignPatterns;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

interface Command {
    void execute();
}

interface Device {
    void on();
    void off();
}

class TvOnCommand implements Command {
    private Tv tv;

    public TvOnCommand (Tv tv) {
        this.tv = tv;
    }
    @Override
    public void execute() {
        tv.on();
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand (Light light) {
        this.light = light;
    }
    @Override
    public void execute() {
        light.on();
    }
}

class Tv implements Device {
    public void on() {
        System.out.println("TV on..");
    }

    public void off() {
        System.out.println("TV off..");
    }
}

class Light implements Device{
    public void on() {
        System.out.println("Light on..");
    }

    public void off() {
        System.out.println("Light off..");
    }
}

class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}
public class CommandPattern {
    public static void main(String[] args) {
        RemoteControl remoteControl = new RemoteControl();

        Tv tv = new Tv();
        remoteControl.setCommand(
                new TvOnCommand(tv)
        );

        remoteControl.pressButton();

        Light light = new Light();

        remoteControl.setCommand(
                new LightOnCommand(light)
        );

        remoteControl.pressButton();
    }
}
