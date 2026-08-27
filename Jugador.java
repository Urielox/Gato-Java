import java.util.Scanner;

public abstract class Jugador {
    protected String nombre;
    protected char simbolo;

    public Jugador(String nombre, char simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    public String getNombre() {
        return nombre;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public abstract int[] elegirCoordenada(Scanner lector);
}