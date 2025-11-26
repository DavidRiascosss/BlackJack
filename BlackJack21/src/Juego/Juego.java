package Juego;

public class Juego {

    private Baraja baraja;
    private Jugador jugador;
    private Dealer dealer;
    private boolean turnoJugador;

    public Juego(String nombreJugador) {
        reiniciarJuego(nombreJugador);
    }

    public void reiniciarJuego(String nombreJugador) {
        this.baraja = new Baraja();
        this.jugador = new Jugador(nombreJugador);
        this.dealer = new Dealer();
        this.turnoJugador = true;
    }

    public void iniciarJuego() {
        jugador.limpiarMano();
        dealer.limpiarMano();
        jugador.recibirCarta(baraja.robarCarta());
        dealer.recibirCarta(baraja.robarCarta());
    }

    public void jugarTurnoJugador(String accion) {
        if (turnoJugador && accion.equalsIgnoreCase("s")) {
            jugador.recibirCarta(baraja.robarCarta());
            if (jugador.getPuntaje() > 21) {
                turnoJugador = false;
            }
        } else {
            turnoJugador = false;
        }
    }

    public void jugarTurnoDealer() {
        while (dealer.debePedirCarta()) {
            dealer.recibirCarta(baraja.robarCarta());
        }
    }

    // Getters
    public Baraja getBaraja() {
        return baraja;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Dealer getDealer() {
        return dealer;
    }

    public boolean esTurnoJugador() {
        return turnoJugador;
    }
}
