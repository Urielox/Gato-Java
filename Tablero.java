public class Tablero {
    private char[][] matriz;

    public Tablero() {
        matriz = new char[3][3];
        limpiarTablero();
    }

    public void limpiarTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = '-';
            }
        }
    }

    public boolean validarMovimiento(int f, int c) {
        if (f < 0 || f > 2 || c < 0 || c > 2) {
            return false;
        }
        return matriz[f][c] == '-';
    }

    public void registrarTiro(int f, int c, char simbolo) {
        matriz[f][c] = simbolo;
    }

    public char getCasilla(int f, int c) {
        return matriz[f][c];
    }

    public boolean verificarGanador(char s) {
        for (int i = 0; i < 3; i++) {
            if (matriz[i][0] == s && matriz[i][1] == s && matriz[i][2] == s) return true;
            if (matriz[0][i] == s && matriz[1][i] == s && matriz[2][i] == s) return true;
        }
        if (matriz[0][0] == s && matriz[1][1] == s && matriz[2][2] == s) return true;
        if (matriz[0][2] == s && matriz[1][1] == s && matriz[2][0] == s) return true;

        return false;
    }
}