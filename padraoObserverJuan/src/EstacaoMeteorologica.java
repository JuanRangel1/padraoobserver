import java.util.ArrayList;
import java.util.List;

public class EstacaoMeteorologica {

    private List<Observer> observadores = new ArrayList<>();
    private int temperaturaAtual;

    public void adicionarObserver(Observer observer) {
        observadores.add(observer);
        System.out.println(" Observer adicionado: " + observer.getClass().getSimpleName());
    }

    public void removerObserver(Observer observer) {
        observadores.remove(observer);
        System.out.println(" Observer removido: " + observer.getClass().getSimpleName());
    }

    public void notificarObservers() {
        System.out.println("\n--- NOTIFICANDO OBSERVERS ---");
        for (Observer observer : observadores) {
            observer.update(temperaturaAtual);
        }
        System.out.println("---------------------------\n");
    }

    public void setNovaTemperatura(int novaTemp) {
        this.temperaturaAtual = novaTemp;
        System.out.println(" Estação: Nova leitura de temperatura: " + novaTemp + "°C");
        notificarObservers();
    }
}