public class DisplayAlerta implements Observer {
    @Override
    public void update(int novaTemperatura) {
        if (novaTemperatura > 30) {
            System.out.println("   [Display Alerta]: ATENÇÃO! Temperatura alta: " + novaTemperatura + "°C!");
        } else {
            System.out.println("  [Display Alerta]: Temperatura normal. (" + novaTemperatura + "°C)");
        }
    }
}