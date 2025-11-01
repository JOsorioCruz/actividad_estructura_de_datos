/**
 * Clase que implementa una pila (Stack) usando un arreglo de tamanio fijo
 * Principio LIFO: Last In, First Out
 */
class Pila<T> {
    private T[] elementos;
    private int tope;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = (T[]) new Object[capacidad];
        this.tope = -1;
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == capacidad - 1;
    }

    /**
     * Apila un elemento en el tope de la pila
     */
    public void push(T elemento) {
        if (estaLlena()) {
            throw new IllegalStateException("Error: La pila está llena.");
        }
        elementos[++tope] = elemento;
    }

    /**
     * Desapila y retorna el elemento del tope de la pila
     */
    public T pop() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: La pila está vacía.");
        }
        T elemento = elementos[tope];
        elementos[tope] = null;
        tope--;
        return elemento;
    }

    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: La pila está vacía.");
        }
        return elementos[tope];
    }

    public int tamanio() {
        return tope + 1;
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Pila vacía: []");
            return;
        }
        System.out.print("Pila (tope → base): [");
        for (int i = tope; i >= 0; i--) {
            System.out.print(elementos[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println("]");
    }
}

/**
 * Programa principal - Prueba simple
 */
public class Ejercicio2_ImplementarPila {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: IMPLEMENTAR UNA PILA ===\n");

        Pila<Integer> pila = new Pila<>(5);

        System.out.println("Apilando elementos...");
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        pila.mostrar();
        System.out.println("tamanio: " + pila.tamanio());

        System.out.println("\nDesapilando elementos...");
        System.out.println("Pop: " + pila.pop());
        System.out.println("Pop: " + pila.pop());

        pila.mostrar();
        System.out.println("tamanio: " + pila.tamanio());
    }
}