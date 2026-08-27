import java.util.Scanner;

public class JugadorCPU extends Jugador {
    private IEstrategiaIA estrategia;

    public JugadorCPU(String nombre, char simbolo, IEstrategiaIA estrategiaInicial) {
        super(nombre, simbolo);
        this.estrategia = estrategiaInicial;
    }

    public void setEstrategia(IEstrategiaIA nuevaEstrategia) {
        this.estrategia = nuevaEstrategia;
    }

    public IEstrategiaIA getEstrategia() {
        return estrategia;
    }

    public int[] calcularCoordenada(Tablero tablero) {
        return estrategia.calcularMovimiento(tablero, this.simbolo);
    }

    @Override
    public int[] elegirCoordenada(Scanner lector) {
        return new int[]{-1, -1};
    }
}