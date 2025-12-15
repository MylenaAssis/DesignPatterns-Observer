package br.com.lena.observer;

import java.io.ObjectStreamException;

public interface Subject {
    public void add(Observer observer);

    public void remove(Observer observer);

    public void notifyAll(String title);
}
