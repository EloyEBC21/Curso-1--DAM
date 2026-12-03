package Tema2.Condicionales;

import java.util.*;

/**
 * Ejercicio7
 */
public class Ejercicio7 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce en que dia se ha hecho el turno:");
        String dia = sc.nextLine().toLowerCase();
        System.out.println();

        System.out.println("Introduce en que turno estabas (M de mañana o T de tarde):");
        String turno = sc.next();
        System.out.println();

        System.out.println("Introduce cuanto tiempo a durado la llamada en minutos: ");
        int duracion = sc.nextInt();
        System.out.println();

        double total;

        switch (dia) {
            case "lunes":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    // El impuesto del 15% se calcula sobre total
                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "martes":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "miercoles":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "jueves":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "viernes":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "sabado":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.15;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.1;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            case "domingo":
                if (turno.equals("M")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.03;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                } else if (turno.equals("T")) {
                    double totalMinutos = 0;
                    if (duracion <= 5) {
                        totalMinutos = duracion * 1.0;
                    } else if (duracion <= 8) {
                        totalMinutos = 5 + ((duracion - 5) * 0.8);
                    } else if (duracion <= 10) {
                        totalMinutos = 5 + (3 * 0.8) + ((duracion - 8) * 0.7);
                    } else {
                        totalMinutos = 5 + (3 * 0.8) + (2 * 0.7) + ((duracion - 10) * 0.5);
                    }

                    double impuestoM = totalMinutos * 0.03;
                    total = totalMinutos + impuestoM;
                    System.out.println("Has cotizado " + total + "€ en total");
                }
                break;
            default:
                System.out.println("Has introducido mal el dia.");
                break;
        }
    }
}