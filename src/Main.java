import java.util.Scanner;

/**
 * Programa principal que integra todos los ejercicios
 * Permite ejecutar cada ejercicio desde un menú interactivo
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarBanner();

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();

            System.out.println("\n" + "=".repeat(60) + "\n");

            switch (opcion) {
                case 1:
                    Ejercicio1_ContarLista.main(null);
                    break;
                case 2:
                    Ejercicio2_ImplementarPila.main(null);
                    break;
                case 3:
                    Ejercicio3_ImplementarCola.main(null);
                    break;
                case 4:
                    Ejercicio4_InvertirPila.main(null);
                    break;
                case 5:
                    Ejercicio5_MinMaxCola.main(null);
                    break;
                case 6:
                    ejecutarTodosLosEjercicios();
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el programa!");
                    System.out.println("Desarrollado por: Jairo Alonso Osorio Cruz");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            if (continuar && opcion != 0) {
                System.out.println("\n" + "=".repeat(60));
                System.out.print("\nPresione ENTER para continuar...");
                scanner.nextLine();
                System.out.println("\n");
            }
        }

        scanner.close();
    }

    private static void mostrarBanner() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                            ║");
        System.out.println("║        ESTRUCTURAS DE DATOS DINÁMICAS LINEALES             ║");
        System.out.println("║                    Unidad 3 - Java                         ║");
        System.out.println("║                                                            ║");
        System.out.println("║              Jairo Alonso Osorio Cruz                      ║");
        System.out.println("║              Kevin Manuel Reyes Paez                       ║");
        System.out.println("║              Jesús Andrés López  Mercado                   ║");
        System.out.println("║              Brayan Argumedo Ceballos                      ║");
        System.out.println("║              Ingeniería de Software                        ║");
        System.out.println("║                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

    private static void mostrarMenu() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    MENÚ PRINCIPAL                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Contar elementos en lista enlazada                   ║");
        System.out.println("║  2. Implementar una pila (Stack)                         ║");
        System.out.println("║  3. Implementar una cola (Queue)                         ║");
        System.out.println("║  4. Invertir elementos de una pila                       ║");
        System.out.println("║  5. Encontrar mínimo y máximo en cola                    ║");
        System.out.println("║  6. Ejecutar todos los ejercicios                        ║");
        System.out.println("║  0. Salir                                                ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.print("\nSeleccione una opción: ");
    }

    private static int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void ejecutarTodosLosEjercicios() {
        System.out.println("EJECUTANDO TODOS LOS EJERCICIOS...\n");

        System.out.println("\n" + "█".repeat(60));
        Ejercicio1_ContarLista.main(null);

        System.out.println("\n\n" + "█".repeat(60));
        Ejercicio2_ImplementarPila.main(null);

        System.out.println("\n\n" + "█".repeat(60));
        Ejercicio3_ImplementarCola.main(null);

        System.out.println("\n\n" + "█".repeat(60));
        Ejercicio4_InvertirPila.main(null);

        System.out.println("\n\n" + "█".repeat(60));
        Ejercicio5_MinMaxCola.main(null);

        System.out.println("\n\n" + "█".repeat(60));
        System.out.println("\n¡TODOS LOS EJERCICIOS COMPLETADOS EXITOSAMENTE!\n");
    }
}