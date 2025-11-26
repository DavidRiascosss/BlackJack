package Juego;

public class Carta {

    private final String valor;
    private final String palo;
    private final int puntaje;

    public Carta(String valor, String palo) {
        this.valor = valor;
        this.palo = palo;
        this.puntaje = calcularPuntaje();
    }

    private int calcularPuntaje() {
        if (valor.equals("A")) {
            return 11;
        }
        if (valor.equals("J") || valor.equals("Q") || valor.equals("K")) {
            return 10;
        }
        return Integer.parseInt(valor);
    }

    // Getters
    public String getValor() {
        return valor;
    }

    public String getPalo() {
        return palo;
    }

    public int getPuntaje() {
        return puntaje;
    }

    @Override
    public String toString() {
        return valor + " de " + palo;
    }
}
