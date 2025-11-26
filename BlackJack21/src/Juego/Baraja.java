package Juego;

import java.util.Random;

public class Baraja {

    private Nodo cabeza;
    private int tamaño;

    private static class Nodo {

        Carta carta;
        Nodo siguiente;

        Nodo(Carta carta) {
            this.carta = carta;
        }
    }

    public Baraja() {
        String[] palos = {"Corazones", "Diamantes", "Treboles", "Picas"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        Carta[] cartas = new Carta[52];

        // Crear y mezclar cartas
        int index = 0;
        for (String palo : palos) {
            for (String valor : valores) {
                cartas[index++] = new Carta(valor, palo);
            }
        }
        mezclarCartas(cartas);

        //  lista enlazada
        for (Carta carta : cartas) {
            agregarCarta(carta);
        }
    }

    private void mezclarCartas(Carta[] cartas) {
        Random rand = new Random();
        for (int i = 0; i < cartas.length; i++) {
            int j = rand.nextInt(cartas.length);
            Carta temp = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temp;
        }
    }

    public void agregarCarta(Carta carta) {
        Nodo nuevoNodo = new Nodo(carta);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
        tamaño++;
    }

    public Carta robarCarta() {
        if (cabeza == null) {
            throw new IllegalStateException("Baraja vacia");
        }
        Carta carta = cabeza.carta;
        cabeza = cabeza.siguiente;
        return carta;
    }
}
