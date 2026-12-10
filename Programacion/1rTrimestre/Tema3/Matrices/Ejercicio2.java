package Tema3.Matrices;
import java.util.*;


/* Ejercicio 19: Sumas al final */

public class Ejercicio2 {

    static Random rand = new Random();

    public static void main(String[] args) {

        int[][] matriz = new int[4][5];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = matriz.length; j >= 0; j--) {
                matriz[i][j]=rand.nextInt(1,51);
            }
        }

        int respuesta = 0, respuestaTotal = 0;
        

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j]+ " ");
                respuesta+=matriz[i][j];
            }
            System.out.print(" -> " + respuesta);
            respuestaTotal+=respuesta;
            respuesta=0;
            System.out.println();
        }
        System.out.println("\n"+"SUMA TOTAL -> " + respuestaTotal);

    }

}