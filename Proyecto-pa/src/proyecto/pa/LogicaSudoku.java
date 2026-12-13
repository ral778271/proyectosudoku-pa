package proyecto.pa;

import java.util.ArrayList;
import java.util.List;

public class LogicaSudoku {

    private final int[][] matrizInicial = {
        {5, 3, 0, 0, 7, 0, 0, 0, 0},
        {6, 0, 0, 1, 9, 5, 0, 0, 0},
        {0, 9, 8, 0, 0, 0, 0, 6, 0},
        {8, 0, 0, 0, 6, 0, 0, 0, 3},
        {4, 0, 0, 8, 0, 3, 0, 0, 1},
        {7, 0, 0, 0, 2, 0, 0, 0, 6},
        {0, 6, 0, 0, 0, 0, 2, 8, 0},
        {0, 0, 0, 4, 1, 9, 0, 0, 5},
        {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    private final int[][] matriz = new int[9][9];
    private final boolean[][] esFija = new boolean[9][9];

    public int contadorComprobaciones = 0;
    public boolean backtracking = true;

    public LogicaSudoku() {
        reiniciar();
    }

    public void reiniciar() {
        huecos.clear();
        indicePaso = 0;
        terminado = false;
        sinSolucion = false;
        contadorComprobaciones = 0;

        for (int i = 0; i < matrizInicial.length; i++) {
            for (int j = 0; j < matrizInicial[i].length; j++) {
                matriz[i][j] = matrizInicial[i][j];
                esFija[i][j] = (matrizInicial[i][j] != 0);
                if (!esFija[i][j]) {
                    huecos.add(new int[]{i, j});
                }
            }
        }
    }

    public boolean resolver() {
        if (backtracking) {
            return resolverBacktracking(matriz);
        } else {
            return resolverHeuristica(matriz);
        }
    }

    public boolean resolverBacktracking(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 0) {
                    for (int k = 1; k <= 9; k++) {
                        if (comprobarNumero(k, i, j, matriz)) {
                            matriz[i][j] = k;

                            if (resolverBacktracking(matriz)) {
                                return true;
                            } else {
                                matriz[i][j] = 0;
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public boolean resolverHeuristica(int[][] matriz) {
        int[] casilla = calcularCasillaConMenosOpciones(matriz);
        if (casilla == null) {
            return true;
        }

        int fila = casilla[0];
        int col = casilla[1];
        int numOpciones = casilla[2];
        if (numOpciones == 0) {
            return false;
        }
        for (int k = 1; k <= 9; k++) {
            if (comprobarNumero(k, fila, col, matriz)) {
                matriz[fila][col] = k;
                if (resolverHeuristica(matriz)) {
                    return true;
                }
                matriz[fila][col] = 0;
            }
        }
        return false;
    }

    public int[] calcularCasillaConMenosOpciones(int[][] matriz) {
        int menorNumeroOpciones = 999;
        int fila = -99;
        int columna = -99;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 0) {
                    int numOpciones = contarOpciones(i, j, matriz);
                    if (numOpciones < menorNumeroOpciones) {
                        menorNumeroOpciones = numOpciones;
                        fila = i;
                        columna = j;
                    }
                }
            }
        }
        if (fila == -99) {
            return null;
        }
        return new int[]{fila, columna, menorNumeroOpciones};
    }

    private int contarOpciones(int fila, int col, int[][] matriz) {
        int contador = 0;
        for (int k = 1; k <= 9; k++) {
            if (comprobarNumero(k, fila, col, matriz)) {
                contador++;
            }
        }
        return contador;
    }

    public boolean comprobarNumero(int numero, int fila, int col, int[][] matriz) {
        contadorComprobaciones++;
        // Recorre el cuadrado de la casilla
        int filaInicialCuadrado = ((fila / 3) * 3);
        int columnaInicialCuadrado = ((col / 3) * 3);
        for (int i = filaInicialCuadrado; i < filaInicialCuadrado + 3; i++) {
            for (int j = columnaInicialCuadrado; j < columnaInicialCuadrado + 3; j++) {
                if (matriz[i][j] == numero) {
                    return false;
                }
            }
        }
        // Recorre los vecinos de fila y columna
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == fila || j == col) {
                    if (matriz[i][j] == numero) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void cambiarValor(int fila, int col, int valor) {
        matrizInicial[fila][col] = valor;
        reiniciar();
    }

    public int[][] getMatriz() {
        return matriz;
    }

    public boolean esCeldaFija(int fila, int col) {
        return esFija[fila][col];
    }

    // Esto es simplemente para la demostracion de como funciona, no es necesario y no resuelve el sudoku
    private int indicePaso = 0;
    private boolean terminado = false;
    private boolean sinSolucion = false;
    private final List<int[]> huecos = new ArrayList<>();

    public boolean darUnPaso() {
        if (terminado || sinSolucion) {
            return false;
        }
        if (indicePaso >= huecos.size()) {
            terminado = true;
            return false;
        }

        int[] pos = huecos.get(indicePaso);
        int fila = pos[0];
        int col = pos[1];
        int inicioK = matriz[fila][col] + 1;

        for (int k = inicioK; k <= 9; k++) {
            if (comprobarNumero(k, fila, col, matriz)) {
                matriz[fila][col] = k;
                indicePaso++;
                if (indicePaso >= huecos.size()) {
                    terminado = true;
                }
                return true;
            }
        }
        matriz[fila][col] = 0;
        indicePaso--;
        if (indicePaso < 0) {
            sinSolucion = true;
            return false;
        }
        return true;
    }
}
