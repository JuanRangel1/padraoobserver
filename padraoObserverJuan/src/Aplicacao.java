public class Aplicacao {
    public static void main(String[] args) {

        EstacaoMeteorologica estacao = new EstacaoMeteorologica();

        Observer displaySimples = new DisplaySimples();
        Observer displayAlerta = new DisplayAlerta();

        estacao.adicionarObserver(displaySimples);
        estacao.adicionarObserver(displayAlerta);

        estacao.setNovaTemperatura(25);

        estacao.setNovaTemperatura(32);

        estacao.removerObserver(displayAlerta);

        estacao.setNovaTemperatura(28);
    }
}