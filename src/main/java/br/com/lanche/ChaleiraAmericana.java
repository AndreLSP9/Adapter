package br.com.lanche;

public class ChaleiraAmericana {
    private final Tomada tomadaBrasileira;

    public ChaleiraAmericana(Tomada tomadaBrasileira) {
        this.tomadaBrasileira = tomadaBrasileira;
    }

    public void ferverAgua() {
        if (this.tomadaBrasileira.getVoltagem() > 110) {
            System.out.println("Chaleira explodiu!");
        } else {
            if (this.tomadaBrasileira.getFase() == 1 && this.tomadaBrasileira.getNeutro() == -1) {
                System.out.println("A água está fervendo!");
            } else {
                System.out.println("A configuração da tomada não é compatível.");
            }
        }
    }
}
