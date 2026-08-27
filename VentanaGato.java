import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class VentanaGato extends JFrame {

    private JButton[][] botones;
    private JLabel etiquetaEstado;
    private JPanel panelTablero;

    // Componentes del Modelo
    private Tablero tablero;
    private IEstrategiaIA estrategiaCPU;
    private int modoJuego; // 0: Fácil (CPU), 1: Difícil (CPU), 2: 2 Jugadores (1 vs 1)
    private char turnoActual;
    private int movimientos;
    private boolean juegoTerminado;

    public VentanaGato() {
        setTitle("Gato POO 4.0 - Edición Swing GUI");
        setSize(480, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);

        tablero = new Tablero();
        
        // 1. Barra superior de estado
        etiquetaEstado = new JLabel("Cargando partida...", SwingConstants.CENTER);
        etiquetaEstado.setFont(new Font("Arial", Font.BOLD, 18));
        etiquetaEstado.setOpaque(true);
        etiquetaEstado.setBackground(new Color(30, 41, 59));
        etiquetaEstado.setForeground(new Color(34, 211, 238));
        etiquetaEstado.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(etiquetaEstado, BorderLayout.NORTH);

        // 2. Tablero de 3x3
        panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(3, 3, 6, 6));
        panelTablero.setBackground(new Color(15, 23, 42));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        botones = new JButton[3][3];
        inicializarBotones();
        add(panelTablero, BorderLayout.CENTER);

        // 3. Solicitar modo de juego e iniciar
        configurarModoDeJuego();
    }

    private void configurarModoDeJuego() {
        String[] opciones = {"Fácil (CPU)", "Difícil (CPU)", "2 Jugadores (1 vs 1)"};
        
        int seleccion = JOptionPane.showOptionDialog(
            this,
            "Selecciona el modo de juego:",
            "Configuración de Partida",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[1]
        );

        // Si cierran la ventana de diálogo, por defecto modo difícil
        if (seleccion == JOptionPane.CLOSED_OPTION) {
            seleccion = 1;
        }

        modoJuego = seleccion;

        if (modoJuego == 0) {
            estrategiaCPU = new EstrategiaAleatoria();
        } else if (modoJuego == 1) {
            estrategiaCPU = new EstrategiaBloqueo();
        } else {
            estrategiaCPU = null; // Modo 2 Jugadores
        }

        reiniciarTablero();
    }

    private void inicializarBotones() {
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                JButton btn = new JButton("");
                btn.setFont(new Font("Arial", Font.BOLD, 48));
                btn.setFocusPainted(false);
                btn.setBackground(new Color(30, 41, 59));
                btn.setForeground(Color.WHITE);

                final int fila = f;
                final int columna = c;

                btn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!juegoTerminado && tablero.validarMovimiento(fila, columna)) {
                            procesarClick(fila, columna);
                        }
                    }
                });

                botones[f][c] = btn;
                panelTablero.add(btn);
            }
        }
    }

    private void procesarClick(int f, int c) {
        // Modo 2 Jugadores Humanos (1 vs 1)
        if (modoJuego == 2) {
            tablero.registrarTiro(f, c, turnoActual);
            botones[f][c].setText(String.valueOf(turnoActual));
            
            if (turnoActual == 'X') {
                botones[f][c].setForeground(new Color(56, 189, 248)); // Azul Cyan
            } else {
                botones[f][c].setForeground(new Color(244, 63, 94)); // Rojo Coral
            }
            movimientos++;

            if (tablero.verificarGanador(turnoActual)) {
                finalizarPartida("🎉 ¡Victoria del Jugador (" + turnoActual + ")!");
                return;
            } else if (movimientos == 9) {
                finalizarPartida("🤝 ¡Empate técnico! Buen juego.");
                return;
            }

            turnoActual = (turnoActual == 'X') ? 'O' : 'X';
            etiquetaEstado.setText("Turno del Jugador (" + turnoActual + ")");
            return;
        }

        // Modo Contra la CPU (Fácil o Difícil)
        tablero.registrarTiro(f, c, 'X');
        botones[f][c].setText("X");
        botones[f][c].setForeground(new Color(56, 189, 248));
        movimientos++;

        if (tablero.verificarGanador('X')) {
            finalizarPartida("🎉 ¡Felicidades! Has ganado la partida.");
            return;
        } else if (movimientos == 9) {
            finalizarPartida("🤝 ¡Empate técnico! Buen juego.");
            return;
        }

        etiquetaEstado.setText("Pensando jugada (CPU)...");
        ejecutarTurnoCPU();
    }

    private void ejecutarTurnoCPU() {
        Timer timerCPU = new Timer(350, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (juegoTerminado) return;

                int[] coord = estrategiaCPU.calcularMovimiento(tablero, 'O');
                int f = coord[0];
                int c = coord[1];

                tablero.registrarTiro(f, c, 'O');
                botones[f][c].setText("O");
                botones[f][c].setForeground(new Color(244, 63, 94));
                movimientos++;

                if (tablero.verificarGanador('O')) {
                    finalizarPartida("🤖 ¡La CPU ha ganado la partida!");
                } else if (movimientos == 9) {
                    finalizarPartida("🤝 ¡Empate técnico! Buen juego.");
                } else {
                    etiquetaEstado.setText("Tu turno (X)");
                }
            }
        });
        timerCPU.setRepeats(false);
        timerCPU.start();
    }

    private void finalizarPartida(String mensaje) {
        juegoTerminado = true;
        etiquetaEstado.setText(mensaje);

        int opcion = JOptionPane.showConfirmDialog(
            this,
            mensaje + "\n\n¿Deseas jugar otra partida?",
            "Fin del Juego",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            configurarModoDeJuego();
        } else {
            System.exit(0);
        }
    }

    private void reiniciarTablero() {
        tablero.limpiarTablero();
        movimientos = 0;
        juegoTerminado = false;
        turnoActual = 'X';

        if (modoJuego == 2) {
            etiquetaEstado.setText("Turno del Jugador (X)");
        } else {
            etiquetaEstado.setText("Tu turno (X)");
        }

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                botones[f][c].setText("");
                botones[f][c].setBackground(new Color(30, 41, 59));
            }
        }
    }
}