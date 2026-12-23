package gamepack;

/**
 *
 */

public class ListaEnlazada {

    private NodoPregunta cabeza;

    public ListaEnlazada() {
        cabeza = null;
    }

    public void insertar(Pregunta pregunta) {
        NodoPregunta nuevoNodo = new NodoPregunta(pregunta);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            NodoPregunta actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
    }

    public void imprimir() {
        NodoPregunta actual = cabeza;
        while (actual != null) {
            System.out.println("Código: " + actual.getPregunta().getCodigo()
                    + ", Pregunta: " + actual.getPregunta().getNombre()
                    + ", Respuesta: " + actual.getPregunta().getRespuesta());
            actual = actual.getSiguiente();
        }
    }

    public NodoPregunta getCabeza() {
        return cabeza;
    }

    public NodoPregunta buscarPreguntaPorCodigo(String codigo) {
        NodoPregunta actual = cabeza;
        while (actual != null) {
            if (actual.getPregunta().getCodigo().equals(codigo)) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

}
