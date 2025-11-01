/**
 * Clase que representa un nodo de la lista enlazada
 */
class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

/**
 * Clase que implementa una lista enlazada simple
 */
class ListaEnlazada<T> {
    private Nodo<T> cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    /**
     * Agrega un elemento al final de la lista
     * @param dato Elemento a agregar
     */
    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
    }

    /**
     * Cuenta la cantidad de elementos en la lista enlazada
     * Complejidad: O(n) donde n es el número de elementos
     * @return Cantidad de elementos en la lista
     */
    public int contarElementos() {
        int contador = 0;
        Nodo<T> actual = cabeza;

        while (actual != null) {
            contador++;
            actual = actual.siguiente;
        }

        return contador;
    }

    /**
     * Muestra todos los elementos de la lista
     */
    public void mostrar() {
        Nodo<T> actual = cabeza;
        System.out.print("Lista: [");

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
 * Programa principal para probar el conteo de elementos
 */
public class Ejercicio1_ContarLista {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: CONTAR ELEMENTOS EN LISTA ENLAZADA ===\n");

        // Crear lista de enteros
        ListaEnlazada<Integer> listaNumeros = new ListaEnlazada<>();

        System.out.println("Agregando elementos a la lista...");
        listaNumeros.agregar(10);
        listaNumeros.agregar(20);
        listaNumeros.agregar(30);
        listaNumeros.agregar(40);
        listaNumeros.agregar(50);

        listaNumeros.mostrar();
        System.out.println("Cantidad de elementos: " + listaNumeros.contarElementos());

        System.out.println("\n--- Prueba con lista de cadenas ---");
        ListaEnlazada<String> listaPalabras = new ListaEnlazada<>();
        listaPalabras.agregar("Java");
        listaPalabras.agregar("Python");
        listaPalabras.agregar("JavaScript");

        listaPalabras.mostrar();
        System.out.println("Cantidad de elementos: " + listaPalabras.contarElementos());

        System.out.println("\n--- Prueba con lista vacía ---");
        ListaEnlazada<Double> listaVacia = new ListaEnlazada<>();
        listaVacia.mostrar();
        System.out.println("Cantidad de elementos: " + listaVacia.contarElementos());
    }
}