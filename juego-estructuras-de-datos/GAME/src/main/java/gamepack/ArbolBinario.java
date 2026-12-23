package gamepack;

/**
 *
 */

public class ArbolBinario {

    private NodoArbol raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public void insertar(String id, String nombre) {
        raiz = insertarRec(raiz, id, nombre);
    }

    private NodoArbol insertarRec(NodoArbol nodoActual, String id, String nombre) {
        if (nodoActual == null) {
            return new NodoArbol(id, nombre);
        }
        if (id.compareTo(nodoActual.getId()) < 0) {
            nodoActual.setIzquierda(insertarRec(nodoActual.getIzquierda(), id, nombre));
        } else if (id.compareTo(nodoActual.getId()) > 0) {
            nodoActual.setDerecha(insertarRec(nodoActual.getDerecha(), id, nombre));
        }
        return nodoActual;
    }

    public NodoArbol buscar(String id) {
        return buscarRec(raiz, id);
    }

    private NodoArbol buscarRec(NodoArbol nodoActual, String id) {
        if (nodoActual == null || nodoActual.getId().equals(id)) {
            return nodoActual;
        }
        if (id.compareTo(nodoActual.getId()) < 0) {
            return buscarRec(nodoActual.getIzquierda(), id);
        } else {
            return buscarRec(nodoActual.getDerecha(), id);
        }
    }

    public void imprimirArbol() {
        imprimirRec(raiz);
    }

    private void imprimirRec(NodoArbol nodoActual) {
        if (nodoActual != null) {
            imprimirRec(nodoActual.getIzquierda());
            System.out.println("ID: " + nodoActual.getId() + ", Nombre: " + nodoActual.getNombre());
            nodoActual.getPreguntas().imprimir();
            imprimirRec(nodoActual.getDerecha());
        }
    }
}
