package Tema5;

import java.util.*;

public class Ejercicio2 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        ArrayList<String> aListProductos = new ArrayList<>();
        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\nSelecciona que quieres hacer:\n" +
                    " 1. Añadir producto\n" +
                    " 2. Eliminar producto por nombre\n" +
                    " 3. Comprobar si se ha añadido un producto\n" +
                    " 4. Listar los productos ordenados\n" +
                    " 5. Vaciar lista\n" +
                    " 0. Salir\n");

            if (!sc.hasNextInt()) {
                System.out.println("\nIntroduce un valor valido, animal\n");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el '\n' residual
            System.out.println();

            if (opcion == 0) {
                System.out.println("Hecho por Eloy Ballester Chust");
            } else if (aListProductos.isEmpty() && opcion != 1) {
                System.out.println("\nPrimero de todo introduce un producto a la lista, animal\n");
            } else {

                switch (opcion) {
                    case 1:
                        System.out.println("Introduce el nuevo producto que quieres añadir:");
                        String newProd = sc.nextLine();
                        if (!newProd.isEmpty()) {
                            addProducto(aListProductos, newProd);
                        } else {
                            System.out.println("El nombre del producto no puede estar vacio.");
                        }
                        break;
                    case 2:
                        System.out.println("Introduce el nombre del producto que quieras excluir:");
                        String delProd = sc.nextLine();
                        delProducto(aListProductos, delProd);
                        break;
                    case 3:
                        System.out.println("Introduce el nombre del producto que quieres comprobar:");
                        String compProd = sc.nextLine();
                        compProducto(aListProductos, compProd);
                        break;
                    case 4:
                        listProducto(aListProductos);
                        break;
                    case 5:
                        voidProducto(aListProductos);
                        System.out.println("Lista vaciada.");
                        break;
                    default:
                        System.out.println("Introduce un valor valido, animal\n");
                        break;
                }

            }

        }

    }

    public static void addProducto(ArrayList<String> listProd, String prod) {
        listProd.add(prod);
    }

    public static void delProducto(ArrayList<String> listProd, String prod) {
        if (!listProd.contains(prod)) {
            System.out.println("\nNo se ha encontrado el producto que deseas eliminar, animal.\n");
        } else {
            System.out.println("\nEliminando... " + prod);
            listProd.remove(prod);
        }
    }

    public static void compProducto(ArrayList<String> listProd, String prod) {
        int index = listProd.indexOf(prod);
        if (index == -1) {
            System.out.println("\nNo se ha encontrado el producto que deseas, animal.\n");
        } else {
            System.out.println("\nSe ha encontrado tu producto " + prod +
                    "\nse encuentra en la posicion " + index);
        }
    }

    public static void listProducto(ArrayList<String> listProd) {
        
        listProd.sort(String.CASE_INSENSITIVE_ORDER); // Esto sirve para ordenar

        for (int i = 0; i < listProd.size(); i++) {
            System.out.println(i + ". " + listProd.get(i));
        }
    }

    public static void voidProducto(ArrayList<String> listProd) {
        listProd.clear();
    }

}