package Tema2.Bucles;
import java.util.*;

public class Ejercicio6 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        /* 20. Evaluación de alumnos */

        boolean salir = true;
        int alumnosTotales = 0;
        int alumnosSuspendidos = 0;
        int alumnosAprobados = 0;
        int alumnosExcelentes = 0;
        double notaExamen;
        double notaPracticas;
        double notaTrabajos;
        double resultado;

        while (salir) {

            /* Preguntamos con el menu principal */
            System.out.println("\n"+"Introduce una de las opciones:");
            System.out.println("1. Introducir notas de nuevo alumno.");
            System.out.println("0. Salir");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    /* Cada vez que introduzcamos la primera opción se autoincremente este valor */
                    alumnosTotales++;

                    /* Preguntamos la nota del examen */
                    System.out.println("\n" + "Introduce la nota del nuevo alumno en su examen.");
                    notaExamen = sc.nextDouble();

                    if (notaExamen < 4.0) {
                        /* Caso que la nota es menor que 4.0 */
                        System.out.println("Suspendido automaticamente.");

                        /* Y añadimos +1 al contador de alumnos suspendidos */
                        alumnosSuspendidos++;

                    } else {
                        /*
                         * Como ya sabemos que la nota es correcta y sabemos que es el 50% de la nota,
                         * directamente lo cambiamos para que este preparado para mas adelante
                         */
                        notaExamen = notaExamen * 0.5;

                        /* Seguimos preguntando */
                        System.out.println("Introduce la nota del nuevo alumno en sus Prácticas.");
                        notaPracticas = sc.nextDouble();

                        if (notaPracticas < 4.0) {

                            /* Caso que la nota es menor que 4.0 */
                            System.out.println("Suspendido automaticamente.");
                            alumnosSuspendidos++;

                        } else {
                            /* El mismo paso previo pero ahora con 30% */
                            notaPracticas = notaPracticas * 0.3;

                            System.out.println("Introduce la nota del nuevo alumno en sus trabajos:");
                            notaTrabajos = sc.nextDouble();

                            if (notaTrabajos < 4.0) {

                                /* Caso que la nota es menor que 4.0 */
                                System.out.println("Suspendido automaticamente.");
                                alumnosSuspendidos++;

                            } else {

                                /* El mismo paso previo pero ahora con 20% */
                                notaTrabajos = notaTrabajos * 0.2;
                                alumnosAprobados++;
                                resultado = (notaExamen + notaPracticas + notaTrabajos) / 3;

                                if (resultado >= 9.0) {
                                    System.out.println("Excelente");
                                    alumnosExcelentes++;
                                }
                            }
                        }
                    }

                    break;
                case 0:
                    /* Caso 0 introducido */
                    System.out.println("Saliendo....");
                    salir = false;
                    break;
                default:
                    /* Caso usuario introduce mal la opción */
                    System.out.println("ERROR: Valor erroeno introducido, introduce 0 / 1.");
                    break;
            }
        }

        System.out.println("Alumnos Introducidos: " + alumnosTotales);
        System.out.println("Alumnos con suspenso automatico: " + alumnosSuspendidos);
        System.out.println("Alumnos aprobados: " + alumnosAprobados);
        System.out.println("Alumnos excelentes: " + alumnosExcelentes);

    }
}