/**
 * Clase que representa un nodo para la cola
 */
class NodoCola<T> {
    T dato;
    NodoCola<T> siguiente;

    public NodoCola(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

/**
 * Clase que implementa una cola (Queue) usando lista enlazada
 * Principio FIFO: First In, First Out
 */
class Cola<T> {
    private NodoCola<T> frente;
    private NodoCola<T> finalCola;
    private int tamanio;

    /**
     * Constructor que inicializa una cola vacía
     */
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamanio = 0;
    }

    /**
     * Verifica si la cola está vacía
     * @return true si está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return frente == null;
    }

    /**
     * Encola un elemento al final de la cola
     * Complejidad: O(1)
     * @param elemento Elemento a encolar
     */
    public void enqueue(T elemento) {
        NodoCola<T> nuevoNodo = new NodoCola<>(elemento);

        if (estaVacia()) {
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.siguiente = nuevoNodo;
            finalCola = nuevoNodo;
        }

        tamanio++;
        System.out.println("Elemento '" + elemento + "' encolado correctamente.");
    }

    /**
     * Desencola y retorna el elemento del frente de la cola
     * Complejidad: O(1)
     * @return Elemento del frente
     * @throws IllegalStateException si la cola está vacía
     */
    public T dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: La cola está vacía. No se puede desencolar.");
        }

        T elemento = frente.dato;
        frente = frente.siguiente;

        if (frente == null) {
            finalCola = null;
        }

        tamanio--;
        return elemento;
    }

    /**
     * Retorna el elemento del frente sin desencolarlo
     * @return Elemento del frente
     * @throws IllegalStateException si la cola está vacía
     */
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: La cola está vacía.");
        }
        return frente.dato;
    }

    /**
     * Retorna el tamanio de la cola
     * @return Número de elementos en la cola
     */
    public int tamanio() {
        return tamanio;
    }

    /**
     * Muestra el contenido de la cola
     */
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Cola vacía: []");
            return;
        }

        System.out.print("Cola (frente → final): [");
        NodoCola<T> actual = frente;

        while (actual != null) {
            System.out.print(actual.dato);
            if (actual.siguiente != null) {
                System.out.print(", ");
            }
            actual = actual.siguiente;
        }

        System.out.println("]");
    }
}

/**
 * Programa principal para probar la implementación de la cola
 */
public class Ejercicio3_ImplementarCola {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: IMPLEMENTAR UNA COLA ===\n");

        Cola<Integer> cola = new Cola<>();

        System.out.println("--- Prueba de operación ENQUEUE ---");
        cola.enqueue(100);
        cola.enqueue(200);
        cola.enqueue(300);
        cola.enqueue(400);
        cola.enqueue(500);

        System.out.println("\nEstado actual de la cola:");
        cola.mostrar();
        System.out.println("tamanio: " + cola.tamanio());
        System.out.println("Elemento al frente: " + cola.peek());

        System.out.println("\n--- Prueba de operación DEQUEUE ---");
        System.out.println("Desencolando: " + cola.dequeue());
        System.out.println("Desencolando: " + cola.dequeue());

        System.out.println("\nEstado actual de la cola:");
        cola.mostrar();
        System.out.println("tamanio: " + cola.tamanio());

        System.out.println("\n--- Agregando más elementos ---");
        cola.enqueue(600);
        cola.enqueue(700);
        cola.mostrar();

        System.out.println("\n--- Vaciando la cola ---");
        while (!cola.estaVacia()) {
            System.out.println("Desencolando: " + cola.dequeue());
        }

        cola.mostrar();

        try {
            System.out.println("\nIntentando desencolar de cola vacía...");
            cola.dequeue();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Prueba con cola de cadenas ---");
        Cola<String> colaClientes = new Cola<>();
        colaClientes.enqueue("Cliente 1");
        colaClientes.enqueue("Cliente 2");
        colaClientes.enqueue("Cliente 3");
        colaClientes.mostrar();
        System.out.println("Atendiendo a: " + colaClientes.dequeue());
        colaClientes.mostrar();
    }
}