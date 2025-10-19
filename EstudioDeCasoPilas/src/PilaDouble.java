/**
 * Implementación de pila enlazada para double (para evaluación postfija).
 */
public class PilaDouble {
    private static class NodoD {
        double dato;
        NodoD siguiente;
        NodoD(double d) { this.dato = d; }
    }

    private NodoD tope;
    private int tamaño;

    public void push(double v) {
        NodoD n = new NodoD(v);
        n.siguiente = tope;
        tope = n;
        tamaño++;
    }

    public double pop() {
        if (isEmpty()) throw new IllegalStateException("Pila vacía. No se puede hacer pop.");
        double v = tope.dato;
        tope = tope.siguiente;
        tamaño--;
        return v;
    }

    public double peek() {
        if (isEmpty()) throw new IllegalStateException("Pila vacía. No se puede hacer peek.");
        return tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public int size() {
        return tamaño;
    }

    public void clear() {
        tope = null;
        tamaño = 0;
    }
}

