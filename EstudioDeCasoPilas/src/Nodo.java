/**
 * Nodo.java
 * Nodo para una pila enlazada de caracteres.
 */
public class Nodo {
    private char dato;
    private Nodo siguiente;

    public Nodo(char dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public char getDato() {
        return dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}


