package br.com.lena.observer;

public class Site implements Observer {
    @Override
    public void update(Subject subject) {
        System.out.println("Recebendo noticia no site" + subject.toString());
    }
}
