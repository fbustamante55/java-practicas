
package gamepack;

/**
 *
 */

public class NodoArbol {
    private String id; 
    private String nombre; 
    private ListaEnlazada preguntas; 
    private NodoArbol izquierda; 
    private NodoArbol derecha; 

    public NodoArbol(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.preguntas = new ListaEnlazada(); 
        this.izquierda = null;
        this.derecha = null;
    }


    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public ListaEnlazada getPreguntas() {
        return preguntas;
    }

    public NodoArbol getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoArbol izquierda) {
        this.izquierda = izquierda;
    }

    public NodoArbol getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoArbol derecha) {
        this.derecha = derecha;
    }

    public void agregarPregunta(Pregunta pregunta) {
        preguntas.insertar(pregunta);
    }
}
