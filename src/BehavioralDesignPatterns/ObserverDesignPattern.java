package BehavioralDesignPatterns;

import java.util.ArrayList;
import java.util.List;

interface Subscriber {
    void update(String video);
}

class YoutubeSubscriber implements Subscriber {
    private String name;

    public YoutubeSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String video) {
        System.out.println("Sending notification to : " + name + "New video uploaded :" + video);
    }
}

class SmsSubscriber implements Subscriber {
    private String name;

    public SmsSubscriber(String name) {
        this.name = name;
    }
    @Override
    public void update(String video) {
        System.out.println("Sending SMS notification to : " + name + "New video uploaded :" + video);
    }
}

class EmailSubscriber implements Subscriber {
    private String name;

    public EmailSubscriber(String name) {
        this.name = name;
    }
    @Override
    public void update(String video) {
        System.out.println("Sending Email notification to : " + name + "New video uploaded :" + video);
    }
}

interface Channel {
    void addUser(Subscriber subscriber);
    void deleteUser(Subscriber subscriber);
    void updateVideo(String video);
    void notifySubscribers();
}

class YoutubeChannel implements Channel {
    private String ChannelName;
    private List<Subscriber> subscribers;
    private String video;

    public YoutubeChannel() {
        subscribers = new ArrayList<>();
    }

    @Override
    public void addUser(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void deleteUser(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void updateVideo(String video) {
        this.video = video;
        notifySubscribers();
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(video);
        }
    }
}

public class ObserverDesignPattern {
    public static void main(String[] args) {
        Channel channel = new YoutubeChannel();
        Subscriber prakash = new YoutubeSubscriber("prakash");
        Subscriber john = new YoutubeSubscriber("john");

        channel.addUser(prakash);
        channel.addUser(john);

        channel.updateVideo("Java Tutorial updated..");

        channel.deleteUser(john);

        channel.updateVideo("Python Tutorial updated..");
    }
}
