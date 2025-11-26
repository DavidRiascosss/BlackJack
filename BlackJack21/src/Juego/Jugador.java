package Juego;

public class Jugador {

    private final String nombre;
    private final Carta[] mano;
    private int contadorCartas;
    private int puntaje;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new Carta[12]; // Máx 12 cartas (A+A+A+A+2+2+2+2+3+3+3+3 = 21)
        this.contadorCartas = 0;
    }

    public void recibirCarta(Carta carta) {
        mano[contadorCartas++] = carta;
        actualizarPuntaje();
    }

    private void actualizarPuntaje() {
        puntaje = 0;
        int ases = 0;
        for (int i = 0; i < contadorCartas; i++) {
            puntaje += mano[i].getPuntaje();
            if (mano[i].getValor().equals("A")) {
                ases++;
            }
        }
        // Ajustar Ases (11 → 1 si puntaje > 21)
        while (puntaje > 21 && ases > 0) {
            puntaje -= 10;
            ases--;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public Carta[] getMano() {
        return mano;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getContadorCartas() {
        return contadorCartas;
    }

    public void limpiarMano() {
        contadorCartas = 0;
        puntaje = 0;
    }
}
