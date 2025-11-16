package br.com.lanche;

public class AdaptadorTomadaAmericana implements Tomada {

    private final TomadaBrasileira tomadaBrasileira;

    public AdaptadorTomadaAmericana(TomadaBrasileira tomadaBrasileira) {
        this.tomadaBrasileira = tomadaBrasileira;
    }

    @Override
    public int getVoltagem() {
        return this.tomadaBrasileira.getVoltagem() / 2;
    }

    @Override
    public int getFase() {
        return this.tomadaBrasileira.getFase();
    }

    @Override
    public int getNeutro() {
        return this.tomadaBrasileira.getNeutro() -1;
    }
}
