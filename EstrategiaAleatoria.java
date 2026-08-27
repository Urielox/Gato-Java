import java.util.Random;

public class EstrategiaAleatoria implements IEstrategiaIA {
    private Random random = new Random();

    @Override
    public int[] calcularMovimiento(Tablero tablero, char simboloPropio) {
        while (true) {
            int f = random.nextInt(3);
            int c = random.nextInt(3);
            if (tablero.validarMovimiento(f, c)) {
                return new int[]{f, c};
            }
        }
    }
}