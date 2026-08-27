import java.util.Random;

public class EstrategiaBloqueo implements IEstrategiaIA {
    private Random random = new Random();

    @Override
    public int[] calcularMovimiento(Tablero tablero, char simboloPropio) {
        char rival = (simboloPropio == 'X') ? 'O' : 'X';

        // 1. Ganar si hay oportunidad inmediata
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (tablero.validarMovimiento(f, c)) {
                    tablero.registrarTiro(f, c, simboloPropio);
                    boolean gana = tablero.verificarGanador(simboloPropio);
                    tablero.registrarTiro(f, c, '-');
                    if (gana) {
                        return new int[]{f, c};
                    }
                }
            }
        }

        // 2. Bloquear si el rival está a un tiro de ganar
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (tablero.validarMovimiento(f, c)) {
                    tablero.registrarTiro(f, c, rival);
                    boolean riesgo = tablero.verificarGanador(rival);
                    tablero.registrarTiro(f, c, '-');
                    if (riesgo) {
                        return new int[]{f, c};
                    }
                }
            }
        }

        // 3. Tomar el centro
        if (tablero.validarMovimiento(1, 1)) {
            return new int[]{1, 1};
        }

        // 4. Casilla aleatoria disponible
        while (true) {
            int f = random.nextInt(3);
            int c = random.nextInt(3);
            if (tablero.validarMovimiento(f, c)) {
                return new int[]{f, c};
            }
        }
    }
}