package Tema2.Condicionales;

import java.util.*;

public class Ejercicio8 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("\n"+"Introduce una hora en formato hh:mm");
        System.out.print("Dime la hora: ");
        String hora = sc.nextLine();
        int horas = Integer.parseInt(hora.substring(0, 2));
        int detectarMinutos = hora.indexOf(":")+1;
        int minutos = Integer.parseInt(hora.substring(detectarMinutos, detectarMinutos + 2));
        System.out.println();

        if (horas >= 24 || minutos >= 60) {
            System.out.println("Has introducido mal la hora.");
        } else if (horas == 23 && minutos == 59) {
            System.out.println("El sigüiente minuto serán las: 00:00");
        } else if (horas != 23 && minutos == 59) {
            System.out.println("El sigüiente minuto serán las: " +  (horas+1) +":00");
        } else {
            System.out.println("El sigüiente minuto serán las: " +  horas +":"+ (minutos+1));
        }

    }
}