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
    
    private final List<int[]> huecos = new ArrayList<>();
    private int indicePaso = 0;
    private boolean terminado = false;
    private boolean sinSolucion = false;
    
    public int contadorComprobaciones = 0;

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
        return resolverBacktracking(matriz);
    }

    public boolean resolverBacktracking(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 0) {
                    for (int k = 1; k <= 9; k++) {
                        contadorComprobaciones++;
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

    public boolean comprobarNumero(int numero, int row, int col, int[][] matriz) {
        // Recorre el cuadrado de la casilla
        int srow = ((row / 3) * 3);
        int scol = ((col / 3) * 3);
        for (int i = srow; i < srow + 3; i++) {
            for (int j = scol; j < scol + 3; j++) {
                if (matriz[i][j] == numero) {
                    return false;
                }
            }
        }
        // Recorre los vecinos de fila y columna
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == row || j == col) {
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
    
    // Esto es simplemente para la demostracion, no es necesario y no resuelve el sudoku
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
            contadorComprobaciones++;
            if (comprobarNumero(k, fila, col, matriz)) {
                matriz[fila][col] = k;
                indicePaso++;
                if (indicePaso >= huecos.size()) {
                    terminado = true;
                }
                return true;
            }
        }
        // 
        matriz[fila][col] = 0;
        indicePaso--;
        if (indicePaso < 0) {
            sinSolucion = true;
            return false;
        }
        return true;
    }

    public int[][] getMatriz() {
        return matriz;
    }

    public boolean esCeldaFija(int fila, int col) {
        return esFija[fila][col];
    }
    
    public int[] getCeldaActualPaso() {
        if (terminado || sinSolucion || indicePaso < 0 || indicePaso >= huecos.size()) {
            return null;
        }
        return huecos.get(indicePaso);
    }

    public boolean isTerminado() {
        return terminado;
    }

    public boolean isSinSolucion() {
        return sinSolucion;
    }
}