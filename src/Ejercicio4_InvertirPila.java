/**
 * Clase que contiene métodos para manipular pilas
 */
class ManipuladorPila {

    /**
     * Invierte los elementos de una pila utilizando una pila auxiliar
     * Complejidad: O(n) donde n es el numero de elementos
     * @param pilaOriginal Pila a invertir
     * @return Nueva pila con elementos invertidos
     */
    public static <T> Pila<T> invertirPila(Pila<T> pilaOriginal) {
        if (pilaOriginal.estaVacia()) {
            System.out.println("La pila está vacía. No hay elementos para invertir.");
            return new Pila<>(1);
        }

        // Crear pilas auxiliares
        Pila<T> pilaAuxiliar = new Pila<>(pilaOriginal.tamanio());
        Pila<T> pilaInvertida = new Pila<>(pilaOriginal.tamanio());

        // Pasar elementos de original a auxiliar (se invierten)
        System.out.println("\nPaso 1: Trasladando elementos a pila auxiliar...");
        while (!pilaOriginal.estaVacia()) {
            T elemento = pilaOriginal.pop();
            pilaAuxiliar.push(elemento);
            System.out.println("  Movido: " + elemento);
        }

        // Restaurar pila original y crear invertida
        System.out.println("\nPaso 2: Restaurando pila original y creando invertida...");
        while (!pilaAuxiliar.estaVacia()) {
            T elemento = pilaAuxiliar.pop();
            pilaOriginal.push(elemento);
            pilaInvertida.push(elemento);
            System.out.println("  Procesado: " + elemento);
        }

        return pilaInvertida;
    }

    /**
     * Invierte una pila usando recursión
     * Metodo alternativo más elegante
     * @param pila Pila a invertir
     */
    public static <T> void invertirPilaRecursivo(Pila<T> pila) {
        if (!pila.estaVacia()) {
            T elemento = pila.pop();
            invertirPilaRecursivo(pila);
            insertarAlFondo(pila, elemento);
        }
    }

    /**
     * Metodo auxiliar para insertar un elemento al fondo de la pila
     * @param pila Pila donde insertar
     * @param elemento Elemento a insertar
     */
    private static <T> void insertarAlFondo(Pila<T> pila, T elemento) {
        if (pila.estaVacia()) {
            pila.push(elemento);
        } else {
            T temp = pila.pop();
            insertarAlFondo(pila, elemento);
            pila.push(temp);
        }
    }
}

/**
 * Programa principal para probar la inversión de pilas
 */
public class Ejercicio4_InvertirPila {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 4: INVERTIR ELEMENTOS DE UNA PILA ===\n");

        // Crear y llenar una pila
        Pila<Integer> pilaOriginal = new Pila<>(6);

        System.out.println("--- Creando pila original ---");
        pilaOriginal.push(1);
        pilaOriginal.push(2);
        pilaOriginal.push(3);
        pilaOriginal.push(4);
        pilaOriginal.push(5);

        System.out.println("\nPila original:");
        pilaOriginal.mostrar();

        // Invertir la pila
        System.out.println("\n--- Invirtiendo la pila ---");
        Pila<Integer> pilaInvertida = ManipuladorPila.invertirPila(pilaOriginal);

        System.out.println("\nPila original (restaurada):");
        pilaOriginal.mostrar();

        System.out.println("\nPila invertida:");
        pilaInvertida.mostrar();

        System.out.println("\n--- Verificación de la inversión ---");
        System.out.println("Tope de pila original: " + pilaOriginal.peek());
        System.out.println("Tope de pila invertida: " + pilaInvertida.peek());

        // Prueba con metodo recursivo
        System.out.println("\n--- Método alternativo: Inversión recursiva ---");
        Pila<String> pilaLetras = new Pila<>(5);
        pilaLetras.push("A");
        pilaLetras.push("B");
        pilaLetras.push("C");
        pilaLetras.push("D");

        System.out.println("Pila antes de invertir:");
        pilaLetras.mostrar();

        ManipuladorPila.invertirPilaRecursivo(pilaLetras);

        System.out.println("\nPila después de invertir (recursivo):");
        pilaLetras.mostrar();

        // Demostración práctica
        System.out.println("\n--- Demostración: Invertir palabra ---");
        String palabra = "JAVA";
        Pila<Character> pilaCaracteres = new Pila<>(palabra.length());

        System.out.println("Palabra original: " + palabra);
        for (char c : palabra.toCharArray()) {
            pilaCaracteres.push(c);
        }

        System.out.print("Palabra invertida: ");
        while (!pilaCaracteres.estaVacia()) {
            System.out.print(pilaCaracteres.pop());
        }
        System.out.println();
    }
}