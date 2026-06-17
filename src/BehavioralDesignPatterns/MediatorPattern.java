package BehavioralDesignPatterns;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator {
    void addUser(User user);
    void sendMessage(String msg, User user);
}

class ChatRoom implements ChatMediator {
    private List<User> users = new ArrayList<>();
    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String msg, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(msg);
            }
        }
    }
}

abstract class User {
    protected ChatMediator chatMediator;
    protected String name;

    public User(ChatMediator mediator, String name) {
        this.chatMediator = mediator;
        this.name = name;
    }


    public abstract void send(String message);

    public abstract void receive(String message);

}

class ChatUser extends User {

    public ChatUser(ChatMediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void send(String message) {
        System.out.println(name + " Send Msg : " + message);
        chatMediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println(name + " Received Msg : " + message);
    }
}

public class MediatorPattern {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();

        User prakash = new ChatUser(chatRoom, "Prakash");
        User john = new ChatUser(chatRoom, "john");

        chatRoom.addUser(john);
        chatRoom.addUser(prakash);


        john.send("Hello everyone");

        prakash.send("Hi John");

    }
}
