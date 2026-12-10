package Tema3.Arrays;

public class Ejercicio2 {

    public static void main(String[] args) {

        char[] chArray = new char[10];
        chArray[0] = 'a';
        chArray[1] = 'x';
        chArray[4] = '@';
        chArray[5] = ' ';
        chArray[8] = '5';
        chArray[9] = 'Q';

        for (int i = 0; i < chArray.length; i++) {
            System.out.println(i + ": " + chArray[i]);
        }

    }
}