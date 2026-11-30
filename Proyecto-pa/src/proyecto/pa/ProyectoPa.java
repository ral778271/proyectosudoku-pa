/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.pa;

/**
 *
 * @author Ricardo
 */
public class ProyectoPa {

    /**
     * @param args the command line arguments
     */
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
    }
    
    public static void resolver(int[][] matriz) {
        calcularVecinos(matriz, 8, 4);
    }
    
    public static void calcularVecinos(int[][] matriz, int row, int col) {
        // Recorre el cuadrado de la casilla 
        int srow = ((row / 3) * 3);
        int scol = ((col / 3) * 3);
        for(int i = srow; i < srow + 3; i++) {
            for(int j = scol; j < scol + 3; j++) {
                System.out.println("c: " + matriz[i][j] + "[" + i + "]" + "[" + j + "]"); 
            }
        }
        // Recorre los vecinos de fila y columna
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] != 0) {
                    if(i == row || j == col) {
                         System.out.println("v: " + matriz[i][j] + "[" + i + "]" + "[" + j + "]");
                    }
                }
            }
        }
    }
}
