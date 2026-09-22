package ActividadEnClases2;

import java.util.Scanner;

public class GestorProductos {

    private Producto[] productosExistentes = new Producto[10];
    private int cantidadActual = 0;
    Scanner entrada = new Scanner(System.in);

    public void registrarProducto() {
        if (cantidadActual < productosExistentes.length) {
            System.out.print("Ingrese el ID del producto: ");
            int id = entrada.nextInt();
            entrada.nextLine();

            boolean idDuplicado = false;
            for (int i = 0; i < cantidadActual; i++) {
                if (productosExistentes[i].getId() == id) {
                    idDuplicado = true;
                    break;
                }
            }

            if (idDuplicado) {
                System.out.println("Ya existe un producto registrado con el ID " + id + ".\n");
            } else {
                System.out.print("Ingrese el nombre del producto: ");
                String nombre = entrada.nextLine();

                Producto nuevoProducto = new Producto();
                nuevoProducto.setId(id);
                nuevoProducto.setNombre(nombre);

                productosExistentes[cantidadActual] = nuevoProducto;
                cantidadActual++;

                System.out.println("ActividadEnClases2.Producto registrado con exito.\n");
            }
        } else {
            System.out.println("No hay mas espacio en el inventario.\n");
        }
    }

    public void visualizarProducto() {
        if (cantidadActual == 0) {
            System.out.println("No hay productos registrados.\n");
            return;
        }

        System.out.println("Lista de Productos");
        for (int i = 0; i < cantidadActual; i++) {
            System.out.println("ID: " + productosExistentes[i].getId() + " | Nombre: " + productosExistentes[i].getNombre());
        }
        System.out.println("--------------------------\n");
    }

    public void buscarProductos(int idProducto) {
        boolean encontrado = false;

        for (int i = 0; i < cantidadActual; i++) {
            if (productosExistentes[i].getId() == idProducto) {
                System.out.println("ActividadEnClases2.Producto encontrado: ");
                System.out.println("ID: " + productosExistentes[i].getId() + " | Nombre: " + productosExistentes[i].getNombre() + "\n");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro ningun producto con el ID: " + idProducto + "\n");
        }
    }
}