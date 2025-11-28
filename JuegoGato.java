import java.util.Scanner;

public class JuegoGato {
    private static char[][] tablero = new char[3][3];
    private static char jugadorActual = 'X';
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarTablero();
        boolean juegoTerminado = false;

        while (!juegoTerminado) {
            mostrarTablero();
            System.out.println("Turno de " + jugadorActual + ". Ingresa fila (1-3) y columna (1-3):");
            
            // 1. Obtener y validar el movimiento
            if (hacerMovimiento()) {
                
                // 2. Verificar el estado del juego
                if (verificarGanador()) {
                    mostrarTablero();
                    System.out.println("¡El jugador " + jugadorActual + " ha ganado!");
                    juegoTerminado = true;
                } else if (verificarEmpate()) {
                    mostrarTablero();
                    System.out.println("¡Es un empate!");
                    juegoTerminado = true;
                } else {
                    // 3. Cambiar de turno
                    cambiarTurno();
                }
            } else {
                System.out.println("Movimiento no válido. Intenta de nuevo.");
            }
        }
        scanner.close();
    }
    
    // --- Métodos de Lógica ---
    
    public static void inicializarTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' '; // Espacio vacío
            }
        }
    }

    public static void mostrarTablero() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean hacerMovimiento() {
        int fila = scanner.nextInt() - 1; // Ajuste a índice 0-2
        int col = scanner.nextInt() - 1;   // Ajuste a índice 0-2

        // Validación: fuera de rango o casilla ocupada
        if (fila < 0 || fila >= 3 || col < 0 || col >= 3 || tablero[fila][col] != ' ') {
            return false;
        }

        // Marcar la casilla
        tablero[fila][col] = jugadorActual;
        return true;
    }

    public static boolean verificarGanador() {
        // Verificar 3 en línea (Filas, Columnas y Diagonales)
        return (verificarFilas() || verificarColumnas() || verificarDiagonales());
    }

    // --- Métodos Auxiliares de Verificación ---

    private static boolean verificarFilas() {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugadorActual && tablero[i][1] == jugadorActual && tablero[i][2] == jugadorActual) {
                return true;
            }
        }
        return false;
    }

    private static boolean verificarColumnas() {
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] == jugadorActual && tablero[1][j] == jugadorActual && tablero[2][j] == jugadorActual) {
                return true;
            }
        }
        return false;
    }

    private static boolean verificarDiagonales() {
        // Diagonal principal (0,0 -> 1,1 -> 2,2)
        if (tablero[0][0] == jugadorActual && tablero[1][1] == jugadorActual && tablero[2][2] == jugadorActual) {
            return true;
        }
        // Diagonal secundaria (0,2 -> 1,1 -> 2,0)
        if (tablero[0][2] == jugadorActual && tablero[1][1] == jugadorActual && tablero[2][0] == jugadorActual) {
            return true;
        }
        return false;
    }

    public static boolean verificarEmpate() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    return false; // Todavía hay espacios vacíos
                }
            }
        }
        return true; // El tablero está lleno y no hay ganador
    }

    public static void cambiarTurno() {
        jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
    }
}