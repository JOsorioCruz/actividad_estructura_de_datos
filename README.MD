# Ejercicios Prácticos de Estructuras de Datos Dinámicas Lineales

## **Jairo Alonso Osorio Cruz**  

## **Kevin Manuel Reyes Páez**

## **Brayan Argumedo Ceballos**

## **Jesús Andrés López  Mercado**

# **Estructuras de Datos**  

**Unidad 3: Implementación de Listas, Pilas y Colas en Java**

---

## Introducción

Las estructuras de datos dinámicas lineales constituyen la base fundamental para el desarrollo de aplicaciones eficientes y escalables en ingeniería de software. La comprensión teórica de conceptos como listas enlazadas, pilas y colas resulta insuficiente sin la experiencia práctica de implementarlas en un lenguaje de programación real. Este conjunto de ejercicios representa una oportunidad invaluable para traducir los conocimientos teóricos adquiridos durante el estudio de la Unidad 3 en habilidades prácticas de programación.

El lenguaje Java, con su paradigma orientado a objetos y su gestión automática de memoria mediante recolección de basura (garbage collection), proporciona un entorno ideal para implementar estas estructuras de datos. La capacidad de crear clases personalizadas, utilizar genéricos y aplicar principios de encapsulamiento permite desarrollar soluciones robustas y reutilizables que reflejan las mejores prácticas de la industria del software.

Los ejercicios propuestos abarcan operaciones fundamentales sobre estructuras de datos lineales: desde el recorrido y conteo de elementos en listas enlazadas hasta operaciones más complejas como la inversión de pilas y la búsqueda de valores extremos en colas. Cada ejercicio ha sido diseñado para reforzar conceptos específicos y desarrollar competencias progresivas en la manipulación de estas estructuras.

La implementación práctica de estos ejercicios permitirá experimentar directamente con las complejidades algorítmicas estudiadas en la teoría, comprender las implicaciones de diseño al elegir entre diferentes implementaciones (arreglos versus listas enlazadas), y desarrollar habilidades de depuración y prueba de código que resultan esenciales en el desarrollo profesional de software.

Este trabajo práctico representa un puente entre la teoría académica y la aplicación real, preparando al estudiante para enfrentar desafíos de programación más complejos en su futuro profesional como ingeniero de software.

---

## Objetivos

### Objetivo General

Implementar y manipular estructuras de datos dinámicas lineales (listas enlazadas, pilas y colas) en lenguaje Java, aplicando los conceptos teóricos estudiados en la Unidad 3 para resolver problemas prácticos de programación que consoliden las competencias técnicas necesarias en el desarrollo de software eficiente.

### Objetivos Específicos

1. **Desarrollar una implementación funcional de lista enlazada** que permita el recorrido y conteo de elementos, demostrando comprensión de la estructura de nodos y punteros en Java.

2. **Implementar una pila (stack) utilizando un arreglo de tamaño fijo**, aplicando el principio LIFO y desarrollando los métodos fundamentales push y pop con su correspondiente manejo de condiciones de desbordamiento.

3. **Crear una cola (queue) basada en lista enlazada**, implementando el principio FIFO mediante los métodos enqueue y dequeue, demostrando la ventaja de las estructuras dinámicas para este tipo de organización.

4. **Diseñar un algoritmo para invertir los elementos de una pila**, aplicando conceptos de manipulación de estructuras de datos y comprendiendo las implicaciones de las operaciones sobre pilas.

5. **Implementar un método de búsqueda de valores mínimo y máximo en una cola** sin modificar su contenido, aplicando técnicas de recorrido no destructivo y análisis de elementos.

6. **Aplicar buenas prácticas de programación en Java**, incluyendo el uso de genéricos, encapsulamiento, manejo de excepciones y documentación adecuada del código.

7. **Desarrollar habilidades de prueba y depuración** mediante la creación de casos de prueba que validen el correcto funcionamiento de cada implementación.

---

## Justificación

La realización de estos ejercicios prácticos se justifica desde múltiples perspectivas académicas, técnicas y profesionales que convergen en la formación integral de un ingeniero de software competente.

Desde el **punto de vista académico**, estos ejercicios representan la aplicación directa de los conceptos teóricos estudiados en las lecturas de Mehlhorn y Sanders, Sedgewick y Wayne, y el módulo de la asignatura. La teoría cobra verdadero significado cuando se implementa en código funcional, permitiendo al estudiante experimentar de primera mano las características de cada estructura de datos, sus ventajas, limitaciones y complejidades algorítmicas.

En el **aspecto técnico**, la implementación de estructuras de datos fundamentales sin recurrir a bibliotecas predefinidas desarrolla una comprensión profunda de los mecanismos subyacentes. Esta comprensión resulta crucial cuando, en situaciones profesionales, se requiere optimizar código, depurar problemas de rendimiento o adaptar estructuras existentes a requisitos específicos. Conocer cómo funcionan internamente las listas, pilas y colas permite tomar decisiones informadas sobre cuándo utilizar ArrayList versus LinkedList, Stack versus Deque, o implementaciones personalizadas versus las proporcionadas por el Java Collections Framework.

Desde la **perspectiva del desarrollo profesional**, estas habilidades son frecuentemente evaluadas en entrevistas técnicas para posiciones de ingeniería de software. La capacidad de implementar una pila, invertir sus elementos o encontrar valores extremos en una cola son ejercicios típicos en procesos de selección de empresas tecnológicas líderes. Dominar estos conceptos abre puertas en el mercado laboral competitivo.

La **diversidad de ejercicios propuestos** garantiza una exposición completa a diferentes aspectos de las estructuras lineales: el ejercicio de conteo en listas enlazadas enseña recorrido básico; la implementación de pila con arreglos expone las limitaciones de tamaño fijo; la cola con lista enlazada demuestra las ventajas de la asignación dinámica; la inversión de pila requiere pensamiento algorítmico; y la búsqueda no destructiva en colas desarrolla habilidades de preservación de estado.

Finalmente, estos ejercicios preparan para **conceptos más avanzados** que se construyen sobre estas bases: árboles binarios utilizan conceptos de nodos enlazados similares a las listas; algoritmos de grafos emplean colas para búsqueda en anchura (BFS) y pilas para búsqueda en profundidad (DFS); y estructuras como priority queues extienden el concepto básico de cola.

La implementación práctica elimina la ilusión de comprensión que a veces proporciona el estudio puramente teórico, obligando al estudiante a enfrentar detalles de implementación, casos límite y errores de programación que enriquecen significativamente el proceso de aprendizaje.

---

## Desarrollo de la Actividad

A continuación se presenta la implementación completa de los cinco ejercicios propuestos en lenguaje Java, siguiendo las mejores prácticas de programación orientada a objetos.

### Ejercicio 1: Contar la cantidad de elementos en una lista enlazada

```java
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
```

### Ejercicio 2: Implementar una pila con arreglo

```java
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
```

### Ejercicio 3: Implementar una cola con lista enlazada

```java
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
    private int tamaño;
    
    /**
     * Constructor que inicializa una cola vacía
     */
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamaño = 0;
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
        
        tamaño++;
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
        
        tamaño--;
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
     * Retorna el tamaño de la cola
     * @return Número de elementos en la cola
     */
    public int tamaño() {
        return tamaño;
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
        System.out.println("Tamaño: " + cola.tamaño());
        System.out.println("Elemento al frente: " + cola.peek());
        
        System.out.println("\n--- Prueba de operación DEQUEUE ---");
        System.out.println("Desencolando: " + cola.dequeue());
        System.out.println("Desencolando: " + cola.dequeue());
        
        System.out.println("\nEstado actual de la cola:");
        cola.mostrar();
        System.out.println("Tamaño: " + cola.tamaño());
        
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
```

### Ejercicio 4: Invertir los elementos de una pila

```java
/**
 * Clase que contiene métodos para manipular pilas
 */
class ManipuladorPila {
    
    /**
     * Invierte los elementos de una pila utilizando una pila auxiliar
     * Complejidad: O(n) donde n es el número de elementos
     * @param pilaOriginal Pila a invertir
     * @return Nueva pila con elementos invertidos
     */
    public static <T> Pila<T> invertirPila(Pila<T> pilaOriginal) {
        if (pilaOriginal.estaVacia()) {
            System.out.println("La pila está vacía. No hay elementos para invertir.");
            return new Pila<>(1);
        }
        
        // Crear pilas auxiliares
        Pila<T> pilaAuxiliar = new Pila<>(pilaOriginal.tamaño());
        Pila<T> pilaInvertida = new Pila<>(pilaOriginal.tamaño());
        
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
     * Método alternativo más elegante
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
     * Método auxiliar para insertar un elemento al fondo de la pila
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
        
        // Prueba con método recursivo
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
```

### Ejercicio 5: Encontrar el mínimo y el máximo en una cola

```java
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
        int tamaño = cola.tamaño();
        for (int i = 0; i < tamaño; i++) {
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
        System.out.println("║    ESTADÍSTICAS DE LA COLA    ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.printf("║ Mínimo:    %18d ║%n", minimo);
        System.out.printf("║ Máximo:    %18d ║%n", maximo);
        System.out.printf("║ Promedio:  %18.2f ║%n", promedio);
        System.out.printf("║ Suma:      %18d ║%n", suma);
        System.out.printf("║ Cantidad:  %18d ║%n", cantidad);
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
        System.out.println("Tamaño de la cola: " + cola.tamaño());
        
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
```

### Archivo Main.java (Programa Principal Integrador)

```java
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
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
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
```

### Estructura del proyecto

```
EstructurasDatos_Unidad3/
│
├── Main.java
├── Ejercicio1_ContarLista.java
├── Ejercicio2_ImplementarPila.java
├── Ejercicio3_ImplementarCola.java
├── Ejercicio4_InvertirPila.java
├── Ejercicio5_MinMaxCola.java
├── ListaEnlazada.java
├── Pila.java
├── Cola.java
├── ManipuladorPila.java
├── AnalizadorCola.java
└── README.md
```

---

## Conclusiones

La implementación práctica de estructuras de datos dinámicas lineales en Java ha permitido consolidar de manera significativa los conceptos teóricos estudiados en la Unidad 3. A través de los cinco ejercicios desarrollados, se ha logrado comprender no solo el funcionamiento abstracto de estas estructuras, sino también los desafíos y consideraciones que surgen al traducir la teoría en código funcional.

El primer ejercicio de conteo de elementos en listas enlazadas demostró la importancia del recorrido secuencial y la manipulación de punteros, conceptos fundamentales que se extienden a todas las estructuras basadas en nodos. La implementación reveló que, aunque la operación de conteo tiene complejidad O(n), la estructura de lista enlazada ofrece ventajas significativas en términos de inserción y eliminación dinámica.

La implementación de la pila utilizando arreglos de tamaño fijo en el segundo ejercicio expuso claramente las limitaciones de las estructuras estáticas y la necesidad de manejo apropiado de condiciones de desbordamiento (overflow) y subdesbordamiento (underflow). El principio LIFO se materializó de forma tangible, permitiendo comprender aplicaciones prácticas como la evaluación de expresiones matemáticas y el backtracking en algoritmos de búsqueda.

El tercer ejercicio, que implementó una cola mediante lista enlazada, demostró las ventajas de combinar estructuras dinámicas con abstracciones específicas. La cola resultante no sufre limitaciones de tamaño como la pila basada en arreglos, ilustrando cómo la elección de la estructura de implementación subyacente impacta directamente en las capacidades y restricciones del tipo abstracto de datos.

El ejercicio de inversión de pilas desarrolló habilidades de pensamiento algorítmico al requerir la manipulación de múltiples pilas y el uso de recursión. Se implementaron dos métodos diferentes (iterativo y recursivo), lo que permitió comparar enfoques y comprender que frecuentemente existen múltiples soluciones válidas para un mismo problema, cada una con sus propias ventajas en términos de elegancia, eficiencia y comprensibilidad.

Finalmente, el ejercicio de búsqueda de mínimo y máximo en colas sin modificar su contenido enfatizó la importancia de preservar el estado de las estructuras de datos cuando es necesario. Esta restricción obligó a implementar estrategias de recorrido no destructivo utilizando estructuras auxiliares, un patrón común en algoritmos reales donde la integridad de los datos es crítica.

Más allá de las implementaciones individuales, este conjunto de ejercicios ha desarrollado competencias transversales esenciales: manejo de excepciones para casos límite, uso de genéricos para crear código reutilizable, aplicación de principios de programación orientada a objetos como encapsulamiento y abstracción, y habilidades de depuración y prueba de software.

La experiencia práctica ha confirmado que la elección de la estructura de datos apropiada constituye una decisión de diseño fundamental que impacta directamente en el rendimiento, la escalabilidad y la mantenibilidad de las aplicaciones. Comprender las complejidades algorítmicas, las ventajas y desventajas de cada estructura, y los contextos apropiados para su uso son competencias que distinguen a un programador competente de uno excepcional.

---

## Bibliografía

### Material del Curso

1. **Módulo de la Unidad 3**: Estructuras de datos dinámicas lineales. Material didáctico del curso de Estructuras de Datos, Universidad de Cartagena.

### Textos Principales

2. Mehlhorn, K., & Sanders, P. (2008). *Algorithms and Data Structures: The Basic Toolbox* (3rd ed.). Springer.  
   Disponible en: https://link.springer.com/book/10.1007/978-3-540-77978-0

3. Ruiz Rodríguez, R. (2009). *Fundamentos de la programación orientada a objetos: una aplicación a las estructuras de datos en Java*. El Cid Editor.  
   Disponible en: https://elibro.unicartagenaproxy.elogim.com/es/lc/unicartagena/titulos/34869

### Textos Complementarios

4. Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.  
   Disponible en: http://algs4.cs.princeton.edu/home/

5. Silva, R. S. (2022). Efficient High-Level Programming in Plain Java. *International Journal of Parallel Programming*.  
   Disponible en: https://springerlink.unicartagenaproxy.elogim.com/content/pdf/10.1007/s10766-022-00747-0?pdf=openurl

6. Botazzi, C. (2012). *Algoritmos y estructuras de datos*.  
   Disponible en: https://cimec.org.ar/~mstorti/aed/aednotes.pdf

### Recursos Multimedia

7. Toala Dueñas, R. (2021). *Estructuras Lineales: Pilas y Colas en Java* [Video].  
   Disponible en: https://youtu.be/_-VsffQPprk

8. Toala Dueñas, R. (2021). *Implementación de Estructuras de Datos en Java* [Video].  
   Disponible en: https://youtu.be/2Mr11Zr77nw

### Documentación Técnica

9. Oracle. (2024). *Java Platform, Standard Edition Documentation*.  
   Disponible en: https://docs.oracle.com/en/java/

10. Oracle. (2024). *Java Collections Framework*.  
    Disponible en: https://docs.oracle.com/javase/tutorial/collections/

---

