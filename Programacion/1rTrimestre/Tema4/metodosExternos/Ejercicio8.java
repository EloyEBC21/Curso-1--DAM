// Archivo: BuscadorString.java
package Tema4.metodosExternos;

import Tema4.funcionesExternas.FuncionesExternas;
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] palabras = {"java", "codigo", "metodo", "array", "java", "clase"};

        System.out.print("Introduce la palabra a buscar: ");
        String objetivo = scanner.nextLine();

        int posicion = FuncionesExternas.buscarString(palabras, objetivo);

        if (posicion != -1) {
            System.out.println("Primera aparición en la posición: " + posicion);
        } else {
            System.out.println("No encontrado (devuelve -1).");
        }

        scanner.close();
    }
}