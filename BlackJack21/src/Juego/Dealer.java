package Juego;

public 
class Dealer extends Jugador {
    public Dealer() {
        super("Dealer");
    }

    public boolean debePedirCarta() {
        // Reglas estándar del blackjack:
        // - El dealer debe pedir carta si tiene 16 o menos
        // - Debe plantarse con 17 o más (incluyendo "soft 17")
        return this.getPuntaje() < 17;
    }

    public void jugarTurno(Baraja baraja) {
        System.out.println("\nTurno del Dealer:");
        while (this.debePedirCarta()) {
            Carta nuevaCarta = baraja.robarCarta();
            this.recibirCarta(nuevaCarta);
            System.out.println("El dealer recibe: " + nuevaCarta);
            System.out.println("Puntaje actual: " + this.getPuntaje());

        }
        System.out.println("El dealer se planta con " + this.getPuntaje());
    }
}
