package br.com.lanche;

public class Main {
    public static void main(String[] args) {
        // X
        // API
        // DLL
        // SDK
        // Framework
        TomadaBrasileira tomadaBrasileira = new TomadaBrasileira();

        //
        AdaptadorTomadaAmericana adaptadorTomadaAmericana = new AdaptadorTomadaAmericana(tomadaBrasileira);

        // Y
        ChaleiraAmericana chaleiraAmericana = new ChaleiraAmericana(adaptadorTomadaAmericana);
        chaleiraAmericana.ferverAgua();
    }
}