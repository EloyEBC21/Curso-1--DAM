package Tema3.Arrays;
import java.util.*;

public class Ejercicio16 {

    static Random rand = new Random();

    public static void main(String[] args) {

        int[] autVel = new int[20];
        int autMax = 0;
        int velMax = 89;
        String autNum = "";
        for (int i = 0; i < autVel.length; i++) {
            autVel[i]=rand.nextInt(90,131);
        }

        for (int i = 0; i < autVel.length; i++) {
            if (autVel[i]>120) {
                autMax++;
                autNum+=" "+i;
            }
            if (autVel[i]>velMax) {
                velMax=autVel[i];
            }
            
        }

        System.out.println("\n" + "Han habido: " + autMax + " vehículo/s que ha/n sobrepasado el límite de velocidad.");
        System.out.println("Los vehículos:" + autNum + " ha/n sido el/los que ha/n sobrepasado el límite de velocidad.");
        System.out.println("La velocidad mas alta registrada es: " + velMax + "Km/h" + "\n");

    }
}