package Tema3.Matrices;

import java.util.*;

/* Ejercicio 20: Módulos y notas */
public class Ejercicio3 {

    static Random rand = new Random();

    public static void main(String[] args) {
        
        int[][] matrizNotas = new int[5][4];

        for (int i = 0; i < matrizNotas.length; i++) {
            for (int j = matrizNotas.length; j >= 0; j--) {
                matrizNotas[i][j]=rand.nextInt(1,51);
            }
        }

        

    }

}