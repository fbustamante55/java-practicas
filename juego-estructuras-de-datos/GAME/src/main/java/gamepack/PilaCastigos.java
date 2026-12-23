/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamepack;

/**
 *
 * @author Fabia
 */
public class PilaCastigos {

    private NodoCastigo tope;

    public PilaCastigos() {
        this.tope = null;
    }

    public void apilar(String valor) {
        NodoCastigo nuevoNodo = new NodoCastigo(valor);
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
        NodoCastigo actual = tope;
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

        NodoCastigo actual = tope;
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
