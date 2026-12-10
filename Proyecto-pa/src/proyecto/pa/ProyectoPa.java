/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.pa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author Ricardo
 */
public class ProyectoPa {

    /**
     * @param args the command line arguments
     */
    static HashMap<String, List<String>> vecinos = new HashMap();
    static TreeMap<String, Integer> casillas = new TreeMap();
    public static void main(String[] args) {
        int[][] matriz = {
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
        
        // Construir casillas de la matriz
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                String coordenada = String.format("[%s][%s]", i, j);
                Casilla ca = new Casilla(coordenada, matriz[i][j]);
                casillas.put(ca.getCoordenada(), ca.getValor());
            }
        }
        
        for(int i = 0; i < matriz.length; i++) {
            if(i % 3 == 0) {
                System.out.println("+-------+-------+-------+");
            }
            for(int j = 0; j < matriz[i].length; j++) {
                if(j % 3 == 0) {
                    System.out.print("| ");
                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.print("|\n");
        }
        System.out.println("+-------+-------+-------+");
        
        if(resolverBacktracking(matriz)) {
            System.out.println("Resuelto");
        }
        else {
            System.out.println("Sudoku imposible");
        }
        
        for(int i = 0; i < matriz.length; i++) {
            if(i % 3 == 0) {
                System.out.println("+-------+-------+-------+");
            }
            for(int j = 0; j < matriz[i].length; j++) {
                if(j % 3 == 0) {
                    System.out.print("| ");
                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.print("|\n");
        }
        System.out.println("+-------+-------+-------+");
        
//          for(int i = 0; i < matriz.length; i++) {
//            if(i % 3 == 0) {
//                System.out.println("+-------+-------+-------+");
//            }
//            for(int j = 0; j < matriz[i].length; j++) {
//                if(j % 3 == 0) {
//                    System.out.print("| ");
//                }
//                System.out.print(casillas.get(String.format("[%s][%s]", i, j)) + " ");
//            }
//            System.out.print("|\n");
//        }
//        System.out.println("+-------+-------+-------+");
    }
    
    public static boolean resolverBacktracking(int[][] matriz) {
        for(int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] == 0) {
                    for(int k = 1; k <= 9; k++) {
                        if(comprobarNumero(k, i, j, matriz)) {
                            matriz[i][j] = k;
                            
                            if(resolverBacktracking(matriz)) {
                                return true;
                            }
                            else {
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
    
    public static boolean comprobarNumero(int numero, int row, int col, int[][] matriz) {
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
    
    public static void resolver(int[][] matriz) {
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                calcularVecinos(matriz, i, j);
            }
        }
        
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                String coordenadaActual = String.format("[%s][%s]", i, j);
                int valorActual = casillas.get(coordenadaActual);
                if(valorActual == 0) {
                    int nuevoValor = nuevoValorCasilla(coordenadaActual);
                    casillas.replace(coordenadaActual, valorActual, nuevoValor);
                }
            }
        }
    }
    
    public static int nuevoValorCasilla(String casillaActual) {
        TreeSet<Integer> numeros = new TreeSet();
        // Recorre los vecinos y guarda su valor en un set
        for (int i = 0; i < vecinos.get(casillaActual).size(); i++) {
            int valorNumero = casillas.get(vecinos.get(casillaActual).get(i));
            if(valorNumero != 0) {
                numeros.add(valorNumero);
            }
        }
        
        // Recorre los valores de todos los vecinos para encontrar el numero menor disponible
        for(int i = 1; i < 10; i++) {
            if(!numeros.contains(i)) {
                System.out.println("minimo: " + i);
                return i;
            }
        }
        System.out.println("estan todas las opciones ocupadas");
        return 0;
    }
    
    public static void calcularVecinos(int[][] matriz, int row, int col) {
        ArrayList<String> vecinosCasilla = new ArrayList();
        // Recorre el cuadrado de la casilla 
        int srow = ((row / 3) * 3);
        int scol = ((col / 3) * 3);
        for(int i = srow; i < srow + 3; i++) {
            for (int j = scol; j < scol + 3; j++) {
                // Comprueba que no sea él mismo
                if (!(i == row && j == col)) {
                    String coordenada = String.format("[%s][%s]", i, j);
                    vecinosCasilla.add(coordenada);
                }
            }
        }
        // Recorre los vecinos de fila y columna
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(i == row || j == col) {
                    // Comprueba que no sea él mismo
                    if (!(i == row && j == col)) {
                        String coordenada = String.format("[%s][%s]", i, j);
                        vecinosCasilla.add(coordenada);
                    }
                }
            }
        }
        String casillaActual = String.format("[%s][%s]", row, col);
        vecinos.put(casillaActual, vecinosCasilla);
    }
}
