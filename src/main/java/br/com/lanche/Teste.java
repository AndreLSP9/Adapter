package br.com.lanche;

public class Teste {
    public static void main(String[] args) {

        TomadaBrasileira tomadaBR = new TomadaBrasileira();

        // Adaptando para padrão americano
        Tomada tomadaUS = new AdaptadorTomadaAmericana(tomadaBR);

        System.out.println("Voltagem adaptada: " + tomadaUS.getVoltagem());
        System.out.println("Fase adaptada: " + tomadaUS.getFase());
        System.out.println("Neutro adaptado: " + tomadaUS.getNeutro());
    }
}
