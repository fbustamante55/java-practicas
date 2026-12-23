package gamepack;

import javax.swing.JOptionPane;
import java.util.Random;

/**
 * Clase principal del Juego de Dados. Maneja jugadores, el lanzamiento de dados
 * y la administración de premios y castigos.
 *
 * Proyecto de curso
 * @version 2.1.8
 */
public class GAME {

    private static ColaJugadores jugadores = new ColaJugadores();
    private static PilaPremios premios = new PilaPremios();
    private static PilaCastigos castigos = new PilaCastigos();
    private static Random random = new Random();
    private static final String VERSION = "2.1.8";
    private static int posicionMaxima; // Declarar la variable de posición máxima
    private static final int META = 20;
    private static ArbolBinario arbol = new ArbolBinario();

    public static void main(String[] args) {
        Object[] options = {"Jugar", "Salir"};
        int inicio = JOptionPane.showOptionDialog(null,
                "BIENVENIDO AL JUEGO DE DADOS \n¿Quieres jugar?",
                "Juego de Dados",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        if (inicio == 0) {
            inicializarPremiosYCastigos();
            seleccionarCantidadJugadores();
            mostrarMenu();
        } else {
            JOptionPane.showMessageDialog(null, "Juego terminado. Hasta la próxima.");
        }
    }

    private static void inicializarPremiosYCastigos() {
        premios.apilar("+2");
        premios.apilar("+8");
        premios.apilar("+0");

        castigos.apilar("-3");
        castigos.apilar("-1"); // -1 significa volver a la posición 1
        castigos.apilar("-5");
    }

    private static void mostrarMenu() {
        Object[] opciones = {
            "Iniciar Juego",
            "Editar Partida",
            "Editar/Añadir Jugadores",
            "Listar Premios/Castigos",
            "Mantener Pilas",
            "Estado Actual Del Juego",
            "Ver Historial",
            "Ayuda",
            "Ver Chatbot",
            "Mantenimiento del Chatbot",
            "Salir"
        };

        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(null,
                    "JUEGO DE DADOS - MENÚ PRINCIPAL\nSeleccione una opción:",
                    "Menú de Juego",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            switch (opcion) {
                case 0 ->
                    jugar();
                case 1 ->
                    editarPartida();
                case 2 ->
                    editarJugadores();
                case 3 ->
                    listarPremiosYCastigos();
                case 4 ->
                    mantenerPilas();
                case 5 ->
                    mostrarEstadoActual();
                case 6 ->
                    verHistorialJugador();
                case 7 ->
                    mostrarAyuda();
                case 8 ->
                    iniciarChatbot();
                case 9 ->
                    mantenimientoChatbot(arbol);
                case 10 ->
                    JOptionPane.showMessageDialog(null, "Juego terminado.");
            }
        } while (opcion != 10);
    }

    private static void seleccionarCantidadJugadores() {
        Object[] opciones = {"1", "2", "3", "4"};
        int cantidad = JOptionPane.showOptionDialog(null,
                "Seleccione la cantidad de jugadores (máximo 4):",
                "Seleccionar jugadores",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        cantidad += 1;
        for (int i = 0; i < cantidad; i++) {
            String nombre = JOptionPane.showInputDialog("Nombre del jugador " + (i + 1) + ":");
            jugadores.encolar(new Jugador(nombre));
        }
    }

    private static void jugar() {
        if (jugadores.estaVacia()) {
            JOptionPane.showMessageDialog(null, "No hay jugadores en la cola.");
            return;
        }

        Jugador jugador = jugadores.desencolar();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int total = dado1 + dado2;
        int nuevaPosicion = jugador.getPosicion() + total;

        if (nuevaPosicion >= META) {
            int rebote = nuevaPosicion - META;
            if (rebote == 0) {
                JOptionPane.showMessageDialog(null, jugador.getNombre() + " ha ganado el juego!");
                System.exit(0); // Terminar el juego
            } else {
                nuevaPosicion = META - rebote; // Rebote hacia atrás
                JOptionPane.showMessageDialog(null, jugador.getNombre() + " se pasó de la meta y rebota a la posición " + nuevaPosicion);
            }
        }

        jugador.setPosicion(nuevaPosicion);

        // Aplicar premios o castigos
        if (total % 2 == 0) {
            String premio = premios.desapilar();
            int valorPremio = Integer.parseInt(premio);
            jugador.setPosicion(jugador.getPosicion() + valorPremio);
            JOptionPane.showMessageDialog(null, "Premio: " + premio + "\nNueva Posición: " + jugador.getPosicion());
        } else {
            String castigo = castigos.desapilar();
            int valorCastigo = Integer.parseInt(castigo);
            jugador.setPosicion(jugador.getPosicion() + valorCastigo);
            JOptionPane.showMessageDialog(null, "Castigo: " + castigo + "\nNueva Posición: " + jugador.getPosicion());
        }

        jugadores.encolar(jugador); // El jugador vuelve a la cola para su próximo turno
    }

    private static void listarPremiosYCastigos() {
        Object[] opciones = {"Listar", "Editar"};
        int seleccion = JOptionPane.showOptionDialog(null,
                "Premios y Castigos",
                "Selecciona una opción",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        if (seleccion == 0) {
            JOptionPane.showMessageDialog(null,
                    "Premios disponibles:\n" + premios.listar()
                    + "\nCastigos disponibles:\n" + castigos.listar(),
                    "Premios y Castigos",
                    JOptionPane.INFORMATION_MESSAGE);
        } else if (seleccion == 1) {
            editarPremiosYCastigos();
        }
    }

    private static void editarPremiosYCastigos() {
        String[] opciones = {"Agregar Premio", "Agregar Castigo", "Eliminar Premio", "Eliminar Castigo", "Volver"};
        int seleccion;

        do {
            seleccion = JOptionPane.showOptionDialog(null,
                    "EDITAR PREMIOS Y CASTIGOS\nSeleccione una opción:",
                    "Editar Premios y Castigos",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            switch (seleccion) {
                case 0 -> {
                    String premio = JOptionPane.showInputDialog("Ingrese el nuevo premio:");
                    if (premio != null && !premio.trim().isEmpty()) {
                        premios.apilar(premio);
                        JOptionPane.showMessageDialog(null, "Premio agregado.");
                    }
                }
                case 1 -> {
                    String castigo = JOptionPane.showInputDialog("Ingrese el nuevo castigo:");
                    if (castigo != null && !castigo.trim().isEmpty()) {
                        castigos.apilar(castigo);
                        JOptionPane.showMessageDialog(null, "Castigo agregado.");
                    }
                }
                case 2 -> {
                    String[] premiosList = premios.listar().split("\n");
                    String premioSeleccionado = (String) JOptionPane.showInputDialog(null,
                            "Seleccione un premio a eliminar:",
                            "Eliminar Premio",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            premiosList,
                            premiosList[0]);

                    if (premioSeleccionado != null) {
                        boolean eliminado = premios.eliminar(premioSeleccionado);
                        if (eliminado) {
                            JOptionPane.showMessageDialog(null, "Premio eliminado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al eliminar el premio.");
                        }
                    }
                }
                case 3 -> {
                    String[] castigosList = castigos.listar().split("\n");
                    String castigoSeleccionado = (String) JOptionPane.showInputDialog(null,
                            "Seleccione un castigo a eliminar:",
                            "Eliminar Castigo",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            castigosList,
                            castigosList[0]);

                    if (castigoSeleccionado != null) {
                        boolean eliminado = castigos.eliminar(castigoSeleccionado);
                        if (eliminado) {
                            JOptionPane.showMessageDialog(null, "Castigo eliminado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al eliminar el castigo.");
                        }
                    }
                }
            }
        } while (seleccion != 4);
    }

    private static void mantenerPilas() {
        JOptionPane.showMessageDialog(null,
                "Estado actual de las Pilas:\n"
                + "Premios: " + premios.listar()
                + "\nCastigos: " + castigos.listar(),
                "Estado de las Pilas",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static void mostrarAyuda() {
        JOptionPane.showMessageDialog(null,
                "CÓMO JUGAR: \n"
                + "1. Seleccione la cantidad de jugadores (máximo 4).\n"
                + "2. Cada jugador lanza dos dados.\n"
                + "3. Se suma el resultado de los dados para avanzar en el tablero.\n"
                + "4. Si el número es par, recibe un premio.\n"
                + "5. Si el número es impar, recibe un castigo.\n"
                + "6. Si el castigo es -1, el jugador regresa a la posición 1.\n"
                + "7. El primer jugador en llegar a la meta gana.\n\n"
                + "Versión: " + VERSION,
                "Ayuda - Juego de Dados",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static void editarJugadores() {
        int opcion;
        do {
            String jugadoresEnSala = jugadores.estaVacia() ? "No hay jugadores en sala." : jugadores.listarJugadores();

            opcion = JOptionPane.showOptionDialog(null,
                    "EDITAR JUGADORES EN SALA\n" + jugadoresEnSala + "\nSeleccione una opción:",
                    "Editar Jugadores",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    new Object[]{"Agregar Jugador", "Eliminar Jugador", "Volver"},
                    "Agregar Jugador");

            switch (opcion) {
                case 0 ->
                    agregarJugador();
                case 1 ->
                    eliminarJugador();
                case 2 ->
                    JOptionPane.showMessageDialog(null, "Volviendo al menú principal.");
            }
        } while (opcion != 2);
    }

    private static void agregarJugador() {
        if (jugadores.contarJugadores() >= 4) {
            JOptionPane.showMessageDialog(null, "No se pueden agregar más jugadores. Máximo 4.");
            return;
        }
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del nuevo jugador:");
        jugadores.encolar(new Jugador(nombre));
    }

    private static void eliminarJugador() {
        if (jugadores.estaVacia()) {
            JOptionPane.showMessageDialog(null, "No hay jugadores en la lista.");
            return;
        }

        String[] nombres = jugadores.obtenerNombresJugadores();
        String jugadorSeleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el jugador a eliminar:",
                "Eliminar Jugador",
                JOptionPane.QUESTION_MESSAGE,
                null,
                nombres,
                nombres[0]);

        if (jugadorSeleccionado != null) {
            boolean eliminado = jugadores.eliminarJugador(jugadorSeleccionado);
            if (eliminado) {
                JOptionPane.showMessageDialog(null, jugadorSeleccionado + " ha sido eliminado.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar el jugador.");
            }
        }
    }

    private static void mostrarEstadoActual() {
        if (jugadores.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La partida aún no ha comenzado.");
            return;
        }

        ListaCircular estadoActual = new ListaCircular();

        NodoJugador actual = jugadores.frente; // Acceder al primer jugador en la cola
        while (actual != null) {
            estadoActual.agregarEstado(actual.jugador.getPosicion(), actual.jugador.getNombre());
            actual = actual.siguiente; // Mover al siguiente jugador
        }

        estadoActual.mostrarEstadoJuego(); // Llamar al método de ListaCircular para mostrar el estado
    }

    private static void verHistorialJugador() {
        if (jugadores.estaVacia()) {
            JOptionPane.showMessageDialog(null, "No hay jugadores en la partida.");
            return;
        }

        String[] nombres = jugadores.obtenerNombresJugadores();
        String jugadorSeleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el jugador para ver su historial:",
                "Ver Historial",
                JOptionPane.QUESTION_MESSAGE,
                null,
                nombres,
                nombres[0]);

        if (jugadorSeleccionado != null) {
            NodoJugador actual = jugadores.frente;
            while (actual != null) {
                if (actual.jugador.getNombre().equalsIgnoreCase(jugadorSeleccionado)) {
                    actual.jugador.verHistorial(); // Mostrar el historial del jugador seleccionado
                    break;
                }
                actual = actual.siguiente;
            }
        }
    }

    private static void editarPartida() {
        Object[] opcionesIngreso = {"Sí", "No"};
        int permitirIngreso = JOptionPane.showOptionDialog(null,
                "¿Permitir ingresar más jugadores después de iniciar el juego?",
                "Permitir Ingreso",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcionesIngreso,
                opcionesIngreso[0]);

        boolean permitirMasJugadores = (permitirIngreso == 0); // 0 es "Sí"

        Object[] opcionesPosicionMaxima = {20, 30, 40, 50, 60, 70, 80, 90, 100};
        int seleccion = JOptionPane.showOptionDialog(null,
                "Seleccione la posición máxima del laberinto:",
                "Seleccionar Posición Máxima",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcionesPosicionMaxima,
                opcionesPosicionMaxima[0]);

        if (seleccion >= 0) {
            posicionMaxima = (int) opcionesPosicionMaxima[seleccion];
            JOptionPane.showMessageDialog(null, "Partida editada con éxito.\n"
                    + "Permitir más jugadores: " + (permitirMasJugadores ? "Sí" : "No") + "\n"
                    + "Posición máxima: " + posicionMaxima);
        } else {
            JOptionPane.showMessageDialog(null, "No se seleccionó ninguna posición máxima.");
        }
    }

    private static void iniciarChatbot() {

        precargarArbol(arbol);
        JOptionPane.showMessageDialog(null, "¡Bienvenido al Chatbot de Preguntas Frecuentes!");
        boolean continuar = true;

        while (continuar) {
            String[] opciones = {"Ver Chatbot", "Salir"};
            int opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción:", "Chatbot",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    verChatbot(arbol);
                    break;
                case 1:
                    continuar = false;
                    JOptionPane.showMessageDialog(null, "¡Gracias por usar el Chatbot! Hasta luego.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void precargarArbol(ArbolBinario arbol) {

        arbol.insertar("1", "Preguntas Frecuentes (FAQ)");
        arbol.insertar("11", "Preguntas para jugadores");
        arbol.insertar("111", "Primera vez que juego");
        arbol.buscar("111").agregarPregunta(new Pregunta("1111", "¿Cuántos Jugadores pueden participar simultáneamente?", "Se tiene un máximo de 4 jugadores."));
        arbol.buscar("111").agregarPregunta(new Pregunta("1112", "¿Hay un tiempo máximo por partida?", "No, el juego termina cuando un jugador alcance la posición máxima."));
        arbol.insertar("112", "Jugador Experimentado");
        arbol.buscar("112").agregarPregunta(new Pregunta("1121", "¿Hay una comunidad de jugadores para enriquecer el juego?", "No, pero es una excelente idea. Te invito a fundarla."));
        arbol.buscar("112").agregarPregunta(new Pregunta("1122", "¿En qué lenguaje fue implementado?", "El juego fue implementado en JAVA."));
        arbol.buscar("112").agregarPregunta(new Pregunta("1123", "¿Cuándo liberan una nueva versión?", "Esperamos liberar una nueva versión en noviembre de 2024."));
        arbol.insertar("12", "Preguntas para Administradores");
        arbol.insertar("121", "Funcionalidades");
        arbol.insertar("1211", "Administrador preguntas");
        arbol.insertar("1212", "Mejorar Juego");
    }

    private static void verChatbot(ArbolBinario arbol) {
        NodoArbol nodoActual = arbol.buscar("1");
        boolean continuar = true;

        while (continuar) {
            StringBuilder mensaje = new StringBuilder("Seleccione una opción:\n");
            mensaje.append(nodoActual.getNombre()).append("\n");

            if (nodoActual.getPreguntas().getCabeza() != null) {
                NodoPregunta actualPregunta = nodoActual.getPreguntas().getCabeza();
                while (actualPregunta != null) {
                    mensaje.append(actualPregunta.getPregunta().getCodigo()).append(": ")
                            .append(actualPregunta.getPregunta().getNombre()).append("\n");
                    actualPregunta = actualPregunta.getSiguiente();
                }
            }

            mensaje.append("\nOpciones:\n");
            if (nodoActual.getIzquierda() != null) {
                mensaje.append("A. Ir a ").append(nodoActual.getIzquierda().getNombre()).append("\n");
            }
            if (nodoActual.getDerecha() != null) {
                mensaje.append("D. Ir a ").append(nodoActual.getDerecha().getNombre()).append("\n");
            }
            mensaje.append("R. Regresar\n");

            String opcion = JOptionPane.showInputDialog(mensaje.toString());

            if (opcion != null) {
                switch (opcion.toUpperCase()) {
                    case "A":
                        nodoActual = nodoActual.getIzquierda();
                        break;
                    case "D":
                        nodoActual = nodoActual.getDerecha();
                        break;
                    case "R":
                        continuar = false;
                        break;
                    default:

                        if (opcion.matches("\\d+")) {
                            NodoPregunta preguntaEncontrada = nodoActual.getPreguntas().buscarPreguntaPorCodigo(opcion);
                            if (preguntaEncontrada != null) {
                                JOptionPane.showMessageDialog(null, preguntaEncontrada.getPregunta().getRespuesta(), "Respuesta", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(null, "Pregunta no encontrada. Intente de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
                        }
                }
            }
        }
    }

    private static void mantenimientoChatbot(ArbolBinario arbol) {
        boolean continuar = true;

        while (continuar) {
            String[] opciones = {"Agregar Nodo", "Agregar Pregunta", "Imprimir Preguntas", "Editar/Añadir Respuestas", "Regresar"};
            int opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción:", "Mantenimiento del Chatbot",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    agregarNodo(arbol);
                    break;
                case 1:
                    agregarPregunta(arbol);
                    break;
                case 2:
                    imprimirPreguntas(arbol);
                    break;
                case 3:
                    editarAgregarRespuestas(arbol);
                    break;
                case 4:
                    continuar = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void agregarNodo(ArbolBinario arbol) {
        String id = JOptionPane.showInputDialog("Ingrese el ID del nuevo nodo:");
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del nuevo nodo:");
        if (id != null && nombre != null) {
            arbol.insertar(id, nombre);
            JOptionPane.showMessageDialog(null, "Nodo agregado exitosamente.");
        }
    }

    private static void agregarPregunta(ArbolBinario arbol) {
        String idNodo = JOptionPane.showInputDialog("Ingrese el ID del nodo al que desea agregar la pregunta:");
        String codigoPregunta = JOptionPane.showInputDialog("Ingrese el código de la pregunta:");
        String nombrePregunta = JOptionPane.showInputDialog("Ingrese el nombre de la pregunta:");
        String respuestaPregunta = JOptionPane.showInputDialog("Ingrese la respuesta de la pregunta:");

        if (idNodo != null && codigoPregunta != null && nombrePregunta != null && respuestaPregunta != null) {
            NodoArbol nodo = arbol.buscar(idNodo);
            if (nodo != null) {
                nodo.agregarPregunta(new Pregunta(codigoPregunta, nombrePregunta, respuestaPregunta));
                JOptionPane.showMessageDialog(null, "Pregunta agregada exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Error: Nodo no encontrado.");
            }
        }
    }

    private static void imprimirPreguntas(ArbolBinario arbol) {
        String idNodo = JOptionPane.showInputDialog("Ingrese el ID del nodo para imprimir las preguntas:");
        if (idNodo != null) {
            NodoArbol nodo = arbol.buscar(idNodo);
            if (nodo != null) {
                StringBuilder preguntas = new StringBuilder("Preguntas en el nodo " + nodo.getNombre() + ":\n");
                NodoPregunta actualPregunta = nodo.getPreguntas().getCabeza();
                if (actualPregunta == null) {
                    preguntas.append("No hay preguntas en este nodo.");
                } else {
                    while (actualPregunta != null) {
                        preguntas.append(actualPregunta.getPregunta().getCodigo()).append(": ")
                                .append(actualPregunta.getPregunta().getNombre()).append("\n");
                        actualPregunta = actualPregunta.getSiguiente();
                    }
                }
                JOptionPane.showMessageDialog(null, preguntas.toString());
            } else {
                JOptionPane.showMessageDialog(null, "Nodo no encontrado.");
            }
        }
    }

    private static void editarAgregarRespuestas(ArbolBinario arbol) {
        String idNodo = JOptionPane.showInputDialog("Ingrese el ID del nodo donde desea editar o agregar respuestas:");
        if (idNodo != null) {
            NodoArbol nodo = arbol.buscar(idNodo);
            if (nodo != null) {
                String codigoPregunta = JOptionPane.showInputDialog("Ingrese el código de la pregunta que desea editar:");
                if (codigoPregunta != null) {
                    NodoPregunta preguntaEncontrada = nodo.getPreguntas().buscarPreguntaPorCodigo(codigoPregunta);
                    if (preguntaEncontrada != null) {
                        // Pregunta encontrada, editar respuesta
                        String nuevaRespuesta = JOptionPane.showInputDialog("Ingrese la nueva respuesta:", preguntaEncontrada.getPregunta().getRespuesta());
                        if (nuevaRespuesta != null) {
                            preguntaEncontrada.getPregunta().setRespuesta(nuevaRespuesta);
                            JOptionPane.showMessageDialog(null, "Respuesta actualizada exitosamente.");
                        }
                    } else {
                        // Pregunta no encontrada, agregar nueva pregunta
                        String nombrePregunta = JOptionPane.showInputDialog("Ingrese el nombre de la nueva pregunta:");
                        String respuestaPregunta = JOptionPane.showInputDialog("Ingrese la respuesta de la nueva pregunta:");
                        if (nombrePregunta != null && respuestaPregunta != null) {
                            nodo.agregarPregunta(new Pregunta(codigoPregunta, nombrePregunta, respuestaPregunta));
                            JOptionPane.showMessageDialog(null, "Pregunta agregada exitosamente.");
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Error: Nodo no encontrado.");
            }
        }
    }

}
