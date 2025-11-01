/**
 * Clase que contiene métodos para analizar colas
 */
class AnalizadorCola {

    /**
     * Encuentra el mínimo y máximo en una cola sin modificarla
     * Complejidad: O(n) donde n es el número de elementos
     * @param cola Cola a analizar
     * @return Arreglo con [mínimo, máximo]
     * @throws IllegalStateException si la cola está vacía
     */
    public static int[] encontrarMinMax(Cola<Integer> cola) {
        if (cola.estaVacia()) {
            throw new IllegalStateException("Error: La cola está vacía.");
        }

        // Cola auxiliar para preservar el orden original
        Cola<Integer> colaAuxiliar = new Cola<>();

        // Inicializar con el primer elemento
        int minimo = cola.peek();
        int maximo = cola.peek();

        System.out.println("\nRecorriendo la cola para encontrar min y max...");

        // Recorrer la cola desencolando y encolando en auxiliar
        int tamanho = cola.tamanio();
        for (int i = 0; i < tamanho; i++) {
            int elemento = cola.dequeue();

            System.out.println("  Analizando: " + elemento);

            if (elemento < minimo) {
                minimo = elemento;
                System.out.println("    → Nuevo mínimo encontrado: " + minimo);
            }

            if (elemento > maximo) {
                maximo = elemento;
                System.out.println("    → Nuevo máximo encontrado: " + maximo);
            }

            colaAuxiliar.enqueue(elemento);
        }

        // Restaurar la cola original
        System.out.println("\nRestaurando cola original...");
        while (!colaAuxiliar.estaVacia()) {
            cola.enqueue(colaAuxiliar.dequeue());
        }

        return new int[]{minimo, maximo};
    }

    /**
     * Encuentra estadísticas completas de la cola
     * @param cola Cola a analizar
     */
    public static void mostrarEstadisticas(Cola<Integer> cola) {
        if (cola.estaVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }

        Cola<Integer> colaAux = new Cola<>();
        int suma = 0;
        int cantidad = 0;
        int minimo = Integer.MAX_VALUE;
        int maximo = Integer.MIN_VALUE;

        while (!cola.estaVacia()) {
            int elemento = cola.dequeue();
            suma += elemento;
            cantidad++;

            if (elemento < minimo) minimo = elemento;
            if (elemento > maximo) maximo = elemento;

            colaAux.enqueue(elemento);
        }

        // Restaurar cola
        while (!colaAux.estaVacia()) {
            cola.enqueue(colaAux.dequeue());
        }

        double promedio = (double) suma / cantidad;

        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║    ESTADÍSTICAS DE LA COLA     ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.printf("║ Mínimo:    %18d  ║%n", minimo);
        System.out.printf("║ Máximo:    %18d  ║%n", maximo);
        System.out.printf("║ Promedio:  %18.2f  ║%n", promedio);
        System.out.printf("║ Suma:      %18d  ║%n", suma);
        System.out.printf("║ Cantidad:  %18d  ║%n", cantidad);
        System.out.println("╚════════════════════════════════╝");
    }
}

/**
 * Programa principal para probar búsqueda de min/max en cola
 */
public class Ejercicio5_MinMaxCola {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 5: ENCONTRAR MÍNIMO Y MÁXIMO EN COLA ===\n");

        Cola<Integer> cola = new Cola<>();

        System.out.println("--- Creando cola con números ---");
        int[] numeros = {45, 12, 87, 23, 56, 9, 78, 34, 91, 5};

        for (int num : numeros) {
            cola.enqueue(num);
        }

        System.out.println("\nCola original:");
        cola.mostrar();

        // Encontrar mínimo y máximo
        int[] resultado = AnalizadorCola.encontrarMinMax(cola);

        System.out.println("\n╔═══════════════════════════════╗");
        System.out.println("║        RESULTADOS             ║");
        System.out.println("╠═══════════════════════════════╣");
        System.out.printf("║ Valor mínimo:    %12d ║%n", resultado[0]);
        System.out.printf("║ Valor máximo:    %12d ║%n", resultado[1]);
        System.out.printf("║ Diferencia:      %12d ║%n", (resultado[1] - resultado[0]));
        System.out.println("╚═══════════════════════════════╝");

        System.out.println("\nVerificando que la cola no se modificó:");
        cola.mostrar();
        System.out.println("Tamaño de la cola: " + cola.tamanio());

        // Estadísticas completas
        System.out.println("\n--- Estadísticas completas ---");
        AnalizadorCola.mostrarEstadisticas(cola);

        // Prueba con diferentes casos
        System.out.println("\n--- Caso de prueba: Números negativos ---");
        Cola<Integer> colaNegativos = new Cola<>();
        int[] numerosNegativos = {-5, -12, 3, -45, 7, -1, 0};

        for (int num : numerosNegativos) {
            colaNegativos.enqueue(num);
        }

        colaNegativos.mostrar();
        int[] resultadoNeg = AnalizadorCola.encontrarMinMax(colaNegativos);
        System.out.println("Mínimo: " + resultadoNeg[0] + ", Máximo: " + resultadoNeg[1]);

        // Caso con un solo elemento
        System.out.println("\n--- Caso de prueba: Un solo elemento ---");
        Cola<Integer> colaUnico = new Cola<>();
        colaUnico.enqueue(42);
        colaUnico.mostrar();

        int[] resultadoUnico = AnalizadorCola.encontrarMinMax(colaUnico);
        System.out.println("Mínimo: " + resultadoUnico[0] + ", Máximo: " + resultadoUnico[1]);

        // Caso con elementos iguales
        System.out.println("\n--- Caso de prueba: Elementos iguales ---");
        Cola<Integer> colaIguales = new Cola<>();
        for (int i = 0; i < 5; i++) {
            colaIguales.enqueue(100);
        }
        colaIguales.mostrar();

        int[] resultadoIguales = AnalizadorCola.encontrarMinMax(colaIguales);
        System.out.println("Mínimo: " + resultadoIguales[0] + ", Máximo: " + resultadoIguales[1]);
    }
}