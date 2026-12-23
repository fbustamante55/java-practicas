package gamepack;

/**
 * Lista doblemente enlazada para almacenar los movimientos de un jugador. Cada
 * nodo representa una posición alcanzada en el tablero.
 *
 * Proyecto de curso
 */
import javax.swing.JOptionPane;

public class ListaDobleMovimientos {

    private NodoDoble cabeza;
    private NodoDoble ultimo;
    private NodoDoble actual; 
    
    public ListaDobleMovimientos() {
        this.cabeza = null;
        this.ultimo = null;
        this.actual = null;
    }

    public void agregarMovimiento(int posicion, String descripcion) {
        NodoDoble nuevo = new NodoDoble(posicion, descripcion);
        if (cabeza == null) {
            cabeza = nuevo;
            ultimo = nuevo;
            actual = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
            nuevo.setAnterior(ultimo);
            ultimo = nuevo;
        }
    }

    public void verHistorial() {
        if (cabeza == null) {
            JOptionPane.showMessageDialog(null, "No hay movimientos en el historial.");
            return;
        }

        NodoDoble temp = cabeza;
        StringBuilder mensaje = new StringBuilder("📜 HISTORIAL DE MOVIMIENTOS 📜\n\n");

        
        int contador = 0;
        NodoDoble aux = cabeza;
        while (aux != null) {
            contador++;
            aux = aux.getSiguiente();
        }
        
        String[] movimientos = new String[contador];
        int index = 0;
        
        while (temp != null) {
            movimientos[index] = "Posición: " + temp.getPosicion() + " - " + temp.getDescripcion();
            temp = temp.getSiguiente();
            index++;
        }

        
        int seleccion = 0;
        while (true) {
            seleccion = JOptionPane.showOptionDialog(null,
                    mensaje.toString(),
                    "Historial de Movimientos",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    movimientos,
                    movimientos[0]);

            if (seleccion == -1) {
                break;
            }

            mensaje.append(movimientos[seleccion]).append("\n");
        }
    }
}
