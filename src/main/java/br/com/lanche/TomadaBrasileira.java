package br.com.lanche;

public class TomadaBrasileira implements Tomada {
    public int getVoltagem() {
        return 220;
    }

    public int getFase() {
        return 1;
    }

    public int getNeutro() {
        return 0;
    }
}
