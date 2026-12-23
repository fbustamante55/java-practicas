package gamepack;

/**
 *
 */
public class Pregunta {

    private String codigo;
    private String nombre;
    private String respuesta;

    public Pregunta(String codigo, String nombre, String respuesta) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.respuesta = respuesta;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

}
