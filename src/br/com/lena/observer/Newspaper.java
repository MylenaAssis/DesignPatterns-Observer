package br.com.lena.observer;

public class Newspaper implements Observer {
    @Override
    public void update(Subject subject) {
        System.out.println("Recebendo noticia no jornal" + subject.toString());
    }
}
