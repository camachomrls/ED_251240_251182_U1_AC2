package ActividadEnClases2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorProductos gestor = new GestorProductos();
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("Oczo");
            System.out.println("1. Registrar producto");
            System.out.println("2. Visualizar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            opcion = entrada.nextInt();
            System.out.println();

            switch (opcion) {
                case 1:
                    gestor.registrarProducto();
                    break;
                case 2:
                    gestor.visualizarProducto();
                    break;
                case 3:
                    System.out.print("Ingresa el ID del producto que deseas buscar: ");
                    int idBuscar = entrada.nextInt();
                    gestor.buscarProductos(idBuscar);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción invalida intenta de nuevo.\n");
            }
        } while (opcion != 4);

        entrada.close();
    }
}