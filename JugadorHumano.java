import java.util.Scanner;

public class JugadorHumano extends Jugador {

    public JugadorHumano(String nombre, char simbolo) {
        super(nombre, simbolo);
    }

    @Override
    public int[] elegirCoordenada(Scanner lector) {
        System.out.println("\n👤 Turno de " + nombre + " (" + simbolo + ")");
        System.out.print("Ingresa la fila (0-2): ");
        int f = lector.nextInt();
        System.out.print("Ingresa la columna (0-2): ");
        int c = lector.nextInt();

        return new int[]{f, c};
    }
}