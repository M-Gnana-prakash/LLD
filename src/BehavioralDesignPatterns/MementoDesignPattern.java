package BehavioralDesignPatterns;

import java.util.ArrayDeque;
import java.util.Deque;

class Memento {
    private String text;

    public Memento(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}

class TextEditor {
    private Deque<Memento> history = new ArrayDeque<>();

    public void save (Memento memento) {
        history.offerLast(memento);
    }

    public void undo () {
        if (history == null) return;
        history.pollLast();
    }

    public void currentString() {
        if (history == null || history.peekLast() == null) return;
        System.out.println(history.peekLast().getText());
    }

}
public class MementoDesignPattern {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.save(new Memento("1"));
        editor.save(new Memento("2"));
        editor.save(new Memento("3"));
        editor.save(new Memento("4"));
        editor.save(new Memento("5"));

        editor.currentString();

        editor.undo();

        editor.currentString();
    }
}
