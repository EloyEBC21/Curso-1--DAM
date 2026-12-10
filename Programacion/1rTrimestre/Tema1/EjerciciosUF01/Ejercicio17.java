import java.util.*;

public class Ejercicio17{
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        System.out.println("Introduce una cantidad de segundos:");
        int segundos = sc.nextInt();
        System.out.println("--- Conversión ---");
        System.out.println();
        System.out.println("Horas: " + (segundos / 3600));
        System.out.println();
        System.out.println("Minutos: " + ((segundos%3600)/60));
        System.out.println();
        System.out.println("Segundos: " + (((segundos%3600)%60)));
    }
}