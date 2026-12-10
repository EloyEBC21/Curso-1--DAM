package Tema3.Arrays;

import java.util.*;

public class Ejercicio17 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        char[] prot = new char[20]; // prot = protocolo.

        /* Verificadores para las preguntas */
        boolean reinicio = false;
        boolean secuencia = false;

        /* Variables para marcar la longitud de cadena */
        int cadDen = 0;
        int cadDenMaX = 0;

        for (int i = 0; i < prot.length; i++) {
            System.out.println("Introduce un carácter:" + "\n" +
                    "A: acceso autorizado" + "\n" +
                    "D: acceso denegado" + "\n" +
                    "E: error de sistema" + "\n" +
                    "R: reinicio del sistema");
            String letra = sc.next().toUpperCase();
            prot[i] = letra.charAt(0);
            System.out.println();
        }

        // Convertimos todo el array de caracteres a un String completo
        String textoCompleto = new String(prot);

        // Comprobamos directamente si contienen las subcadenas buscadas
        secuencia = textoCompleto.contains("DDE");
        reinicio = textoCompleto.contains("ER");

        // Bucle solo para calcular la cadena de 'D' más larga
        for (int i = 0; i < prot.length; i++) {
            if (prot[i] == 'D') {
                cadDen++;
                if (cadDen > cadDenMaX) {
                    cadDenMaX = cadDen;
                }
            } else {
                cadDen = 0;
            }
        }

        // Resultados
        String respuestaSecuencia = secuencia ? "Si" : "No";
        System.out.println("\n" + "¿Se ha encontrado la cadena D, D, E de manera seguida ?: " + respuestaSecuencia);

        String respuestaReinicio = reinicio ? "Si" : "No";
        System.out.println("¿Se ha encontrado una E antes que una R ?: " + respuestaReinicio);
        
        System.out.println("¿Cuál ha sido la cadena de acceso denegado más larga?: " + cadDenMaX);
    }
}