package br.com.lena.observer;

import java.util.ArrayList;
import java.util.List;

public class Journalist implements Subject {

    public List<Observer> observers = new ArrayList<>();

    @Override
    public String toString() {
        return "Journalist{" +
                "title='" + title + '\'' +
                '}';
    }

    private String title;

    @Override
    public void add(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void remove(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyAll(String title) {
        this.title = title;
        for (Observer ob : this.observers) {
            ob.update(this);
        }

    }
}
