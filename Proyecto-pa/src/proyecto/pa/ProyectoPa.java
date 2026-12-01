/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.pa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Ricardo
 */
public class ProyectoPa {

    /**
     * @param args the command line arguments
     */
    static HashMap<String, List<String>> vecinos = new HashMap();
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
        
        resolver(matriz);
        //System.out.println(vecinos.get("[0][0]").size());
        for(String i: vecinos.keySet()) {
            System.out.println(i + " tiene vecinos a " + vecinos.get(i));
        }
    }
    
    public static void resolver(int[][] matriz) {
        for(int i = 0; i < matriz.length / 3; i++) {
            for(int j = 0; j < matriz[i].length / 3; j++) {
                calcularVecinos(matriz, i, j);
            }
        }
    }
    
    public static void calcularVecinos(int[][] matriz, int row, int col) {
        ArrayList<String> v = new ArrayList();
        // Recorre el cuadrado de la casilla 
        int srow = ((row / 3) * 3);
        int scol = ((col / 3) * 3);
        for(int i = srow; i < srow + 3; i++) {
            for (int j = scol; j < scol + 3; j++) {
                // Comprueba que no sea él mismo
                if (!(i == row && j == col)) {
                    v.add(String.format("[%s][%s]", i, j));
                    //v.add("[" + i + "]" + "[" + j + "]");
                }
            }
        }
        // Recorre los vecinos de fila y columna
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(i == row || j == col) {
                    // Comprueba que no sea él mismo
                    if (!(i == row && j == col)) {
                        v.add(String.format("[%s][%s]", i, j));
                        //v.add("[" + i + "]" + "[" + j + "]");
                    }
                }
            }
        }
        vecinos.put("[" + row + "]" + "[" + col + "]", v);
    }
}
