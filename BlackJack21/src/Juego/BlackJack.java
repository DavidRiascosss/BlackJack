package Juego;

import java.util.Scanner;

public class BlackJack {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("!Bienvenido a Blackjack 21 !");
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        Juego juego = new Juego(nombre);
        boolean jugarOtraVez = true;

        while (jugarOtraVez) {
            jugarPartida(juego, scanner);

            System.out.print("\nQuieres jugar otra vez? (s/n): ");
            String opcion = scanner.nextLine();
            if (!opcion.equalsIgnoreCase("s")) {
                jugarOtraVez = false;
            } else {
                juego.reiniciarJuego(nombre);
            }
        }

        System.out.println("\n!Gracias por jugar!");
        scanner.close();
    }

    private static void jugarPartida(Juego juego, Scanner scanner) {
        juego.iniciarJuego();

        // Mostrar cartas iniciales
        System.out.println("\n--- Tu carta ---");
        mostrarMano(juego.getJugador());
        System.out.println("Puntaje: " + juego.getJugador().getPuntaje());

        System.out.println("\n--- Carta del Dealer ---");
        System.out.println(juego.getDealer().getMano()[0]);

        // Turno del jugador
        while (juego.esTurnoJugador() && juego.getJugador().getPuntaje() <= 21) {
            System.out.print("\nPedir carta? (s/n): ");
            String opcion = scanner.nextLine();

            if (opcion.equalsIgnoreCase("s")) {
                juego.getJugador().recibirCarta(juego.getBaraja().robarCarta());
                System.out.println("\n--- Tu mano ---");
                mostrarMano(juego.getJugador());
                System.out.println("Puntaje: " + juego.getJugador().getPuntaje());

                if (juego.getJugador().getPuntaje() > 21) {
                    juego.jugarTurnoJugador("n");
                }
            } else {
                juego.jugarTurnoJugador("n");
            }
        }

        // Turno del dealer
        if (juego.getJugador().getPuntaje() <= 21) {
            juego.jugarTurnoDealer();
            System.out.println("\n--- Mano del Dealer ---");
            mostrarMano(juego.getDealer());
            System.out.println("Puntaje: " + juego.getDealer().getPuntaje());
        }

        // Resultado
        mostrarResultado(juego);
    }

    private static void mostrarMano(Jugador jugador) {
        for (int i = 0; i < jugador.getContadorCartas(); i++) {
            System.out.println(jugador.getMano()[i]);
        }
    }

    private static void mostrarResultado(Juego juego) {
        int puntajeJ = juego.getJugador().getPuntaje();
        int puntajeD = juego.getDealer().getPuntaje();

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Jugador:" + puntajeJ + " | Dealer: " + puntajeD);

        if (puntajeJ > 21) {
            System.out.println("Te pasaste de 21. !Perdiste!");
        } else if (puntajeD > 21) {
            System.out.println("Dealer se paso. !Ganaste!");
        } else if (puntajeJ > puntajeD) {
            System.out.println("!Ganaste!");
        } else if (puntajeJ == puntajeD) {
            System.out.println("Empate.");
        } else {
            System.out.println("Dealer gana.");
        }
    }
}
