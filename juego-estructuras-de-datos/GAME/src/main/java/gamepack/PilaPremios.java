package gamepack;

/**
 * pila premios donde se manejan los premios
 *
 * Proyecto de curso
 * @version 2.1.8
 */

public class PilaPremios {

    private NodoPremio tope;

    public PilaPremios() {
        this.tope = null;
    }

    public void apilar(String valor) {
        NodoPremio nuevoNodo = new NodoPremio(valor);
        if (tope != null) {
            nuevoNodo.siguiente = tope;
        }
        tope = nuevoNodo;
    }

    public String desapilar() {
        if (tope == null) {
            return "0";
        }
        String valor = tope.valor;
        tope = tope.siguiente;
        return valor;
    }

    public String listar() {
        StringBuilder lista = new StringBuilder("Elementos en la pila:\n");
        NodoPremio actual = tope;
        while (actual != null) {
            lista.append(actual.valor).append("\n");
            actual = actual.siguiente;
        }
        return lista.toString();
    }

    public boolean eliminar(String valor) {
        if (tope == null) {
            return false;
        }

        if (tope.valor.equals(valor)) {
            tope = tope.siguiente;
            return true;
        }

        NodoPremio actual = tope;
        while (actual.siguiente != null) {
            if (actual.siguiente.valor.equals(valor)) {
                actual.siguiente = actual.siguiente.siguiente;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }
}
