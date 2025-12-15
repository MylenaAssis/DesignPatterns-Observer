import br.com.lena.observer.Journalist;
import br.com.lena.observer.Newspaper;
import br.com.lena.observer.Site;
import br.com.lena.observer.TV;

public class Main {
    public static void main(String[] args) {
        Journalist journalist = new Journalist();
        journalist.add(new TV());
        journalist.add(new Site());
        journalist.add(new Newspaper());
        journalist.notifyAll("Teste");
    }
}