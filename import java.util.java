import java.util.Scanner;

public class Inventario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos para nombres y cantidades
        String[] nombres = new String[10];
        int[] cantidades = new int[10];

        // ── REGISTRO DE PRODUCTOS ─────────────────────────────
        System.out.println("=== REGISTRO DE INVENTARIO ===");
        System.out.println("Ingrese los 10 productos:\n");

        for (int i = 0; i < 10; i++) {
            System.out.print("Nombre del producto " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            // Validacion: cantidad debe ser >= 0
            int cantidad = -1;
            while (cantidad < 0) {
                System.out.print("Cantidad disponible: ");
                cantidad = sc.nextInt();
                if (cantidad < 0) {
                    System.out.println("Error: la cantidad no puede ser negativa. Intente de nuevo.");
                }
            }
            cantidades[i] = cantidad;
            sc.nextLine(); // limpiar buffer
            System.out.println();
        }

        // ── LISTADO DE PRODUCTOS ──────────────────────────────
        System.out.println("=== LISTADO DE PRODUCTOS ===");
        System.out.printf("%-5s %-20s %s%n", "No.", "Producto", "Existencias");
        System.out.println("----------------------------------");

        for (int i = 0; i < 10; i++) {
            System.out.printf("%-5d %-20s %d%n", (i + 1), nombres[i], cantidades[i]);
        }

        // ── ESTADISTICAS ──────────────────────────────────────
        System.out.println("\n=== ESTADISTICAS DEL INVENTARIO ===");

        int sumaTotal = 0;
        int indiceMax = 0;
        int indiceMin = 0;

        for (int i = 0; i < 10; i++) {
            sumaTotal += cantidades[i];

            if (cantidades[i] > cantidades[indiceMax]) {
                indiceMax = i;
            }
            if (cantidades[i] < cantidades[indiceMin]) {
                indiceMin = i;
            }
        }

        System.out.println("Total de productos registrados : 10");
        System.out.println("Suma total de existencias      : " + sumaTotal);
        System.out.println("Producto con MAS existencias   : " + nombres[indiceMax] + " (" + cantidades[indiceMax] + ")");
        System.out.println("Producto con MENOS existencias : " + nombres[indiceMin] + " (" + cantidades[indiceMin] + ")");

        // ── BUSQUEDA POR NOMBRE ───────────────────────────────
        System.out.println("\n=== BUSQUEDA DE PRODUCTO ===");
        System.out.print("Ingrese el nombre del producto a buscar: ");
        String busqueda = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < 10; i++) {
            if (nombres[i].equalsIgnoreCase(busqueda)) {
                System.out.println("Producto encontrado: " + nombres[i]);
                System.out.println("Existencias actuales: " + cantidades[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("El producto \"" + busqueda + "\" no fue encontrado en el inventario.");
        }

        System.out.println("\nPrograma finalizado.");
        sc.close();
    }
}