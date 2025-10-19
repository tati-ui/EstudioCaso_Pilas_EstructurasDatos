/**
 * Implementación de una pila enlazada para caracteres (char).
 */
public class Pila {
    private Nodo tope;
    private int tamaño;

    public Pila() {
        this.tope = null;
        this.tamaño = 0;
    }

    /** Apila un carácter en O(1). */
    public void push(char c) {
        Nodo nuevo = new Nodo(c);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamaño++;
    }

    /** Desapila y retorna el tope en O(1). Lanza IllegalStateException si está vacía. */
    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía. No se puede hacer pop.");
        }
        char valor = tope.getDato();
        tope = tope.getSiguiente();
        tamaño--;
        return valor;
    }

    /** Consulta el tope sin desapilar en O(1). */
    public char peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía. No se puede hacer peek.");
        }
        return tope.getDato();
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public int size() {
        return tamaño;
    }

    /** Vacía la pila en O(1). */
    public void clear() {
        tope = null;
        tamaño = 0;
    }

    /** Retorna representación texto desde tope a base. O(n). */
    public String mostrar() {
        StringBuilder sb = new StringBuilder("tope -> [");
        Nodo actual = tope;
        while (actual != null) {
            sb.append(actual.getDato());
            actual = actual.getSiguiente();
            if (actual != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

