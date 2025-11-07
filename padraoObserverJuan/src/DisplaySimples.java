public class DisplaySimples implements Observer {
    @Override
    public void update(int novaTemperatura) {
        System.out.println("  [Display Simples]: A temperatura atual é " + novaTemperatura + "°C.");
    }
}