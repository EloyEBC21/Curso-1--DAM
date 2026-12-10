package Tema3.Arrays;
import java.util.*;

public class Ejercicio12 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);



    public static void main(String[] args) {

        String[] pedidos = new String[12];

        for (int i = 0; i < pedidos.length; i++) {
            System.out.println("Introduce el nombre del pedido num : " + i);
            pedidos[i] = sc.nextLine();
        }

        System.out.println("Introduce el nombre del pedido que quieras comprobar:");
        String pedido = sc.nextLine();
        int cont = 0, encontrado = 0;

        for (String string : pedidos) {
            if (string == pedido) {
                if (cont!=0) {
                    encontrado=cont;
                }
            } else {cont++;}
        }

        if (encontrado!=0) {
            System.out.println("Se ha encontrado tu pedido, es el número: " + (encontrado));
        } else {
            System.out.println("No se ha encontrado tu pedido.");
        }

    }
}