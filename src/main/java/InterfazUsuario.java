import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;

    /**
     * @param maxEjercicios
     * @param maxEstiramientos
     * @param maxRutinasEnCatalogo
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        // Inicialización de la herramienta de entrenamiento
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        this.planificador = new PlanificadorSemanal();
    }

    /**
     * @param maxEjercicios
     * @param maxEstiramientos
     * @param maxRutinasEnCatalogo
     * @param archivoRutinas
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivoRutinas);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
        // Cargar las rutinas predefinidas al iniciar la aplicación
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    /**
     * @param scanner
     */
    private void menuPrincipal(Scanner scanner) {
        // Muestra el menú principal y gestiona la entrada del usuario para dirigirlo a la opción seleccionada
        int opcion = 0;
        while (opcion != 7) {
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();
            opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 7);
            switch (opcion) {
                case 1 -> agregarRutina(scanner);
                case 2 -> consultarRutina(scanner);
                case 3 -> planificarEntrenamientos(scanner);
                case 4 -> guardarRutinas(scanner);
                case 5 -> cargarRutinas(scanner);
                case 6 -> guardarPlanSemanal(scanner);
                default -> {
                }
            }
        }
    }

    /**
     * @param scanner
     */
    private void agregarRutina(Scanner scanner) {
        // Solicita al usuario los datos de la rutina y la añade al catálogo
        String nomRutina = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
        Rutina rutina = new Rutina(nomRutina, maxEjercicios, maxEstiramientos);
        String ejercicio = Utilidades.leerCadena(scanner, "Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        while (!ejercicio.equalsIgnoreCase("fin")) {
            rutina.agregarEjercicio(ejercicio);
            ejercicio = Utilidades.leerCadena(scanner, "Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        }
        String estiramiento = Utilidades.leerCadena(scanner, "Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        while (!estiramiento.equalsIgnoreCase("fin")) {
            rutina.agregarEstiramiento(estiramiento);
            estiramiento = Utilidades.leerCadena(scanner, "Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        }
        if (catalogo.agregarRutina(rutina)) {
            System.out.println("¡Rutina agregada exitosamente!");
        } else {
            System.out.println("No se pudo añadir la rutina.");
        }

    }

    private void consultarRutina(Scanner scanner) {
        // Busca una rutina por su nombre y activa el menú de edición
        Rutina[] rutinas = buscarRutinaPorNombre(scanner);
        if (rutinas.length == 0) {
            System.out.println("No se encontraron rutinas.");
            return;
        }
        Rutina seleccionada = seleccionarRutina(scanner, rutinas);
        editarRutina(scanner, seleccionada);
    }

    /**
     *
     * @param scanner
     * @return
     */
    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        Rutina rutinas = null;
        boolean terminar = false;
        while (!terminar) {
            String nomRutina = Utilidades.leerCadena(scanner, "Introduce el texto de la rutina a buscar (-FIN- para volver): ");
            if (nomRutina.equalsIgnoreCase("-FIN-")) {
                terminar = true;
            } else {
                Rutina[] encontradas = catalogo.buscarRutinaPorNombre(nomRutina);
                if (encontradas.length == 0) {
                    System.out.println("No se encontraron rutinas.");
                } else {
                    rutinas = seleccionarRutina(scanner, encontradas);
                    terminar = true;
                }
            }
        }
        return rutinas; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA (null si el usuario cancela)
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        // Pantalla de edición de rutina
        StringBuilder sb = new StringBuilder();
        sb.append("1. ").append("Añadir ").append("ejercicio").append("\n");
        sb.append("2. ").append("Añadir ").append("estiramiento").append("\n");
        sb.append("3. ").append("Eliminar ").append("rutina").append("\n");
        sb.append("4. ").append("Volver").append("\n");
        int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 4);
        switch (opcion) {
            case 1 ->
                    seleccionada.agregarEjercicio(Utilidades.leerCadena(scanner, "Introduce el ejercicio a añadir: "));
            case 2 ->
                    seleccionada.agregarEstiramiento(Utilidades.leerCadena(scanner, "Introduce el estiramiento a añadir: "));
            case 3 -> {
                catalogo.eliminarRutina(seleccionada);
                System.out.println("Rutina eliminada.");
            }
            case 4 -> menuPrincipal(scanner);
        }
    }

    /**
     *
     * @param scanner
     * @param rutinas
     * @return
     */
    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        // Muestra las rutinas encontradas y solicita al usuario que elija una
        StringBuilder sb = new StringBuilder();
        sb.append("Rutinas encontradas:").append("\n");
        for (int i = 0; i < rutinas.length; i++) {
            sb.append(i + 1).append(". ").append(rutinas[i]).append("\n");
        }
        int opcion = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, rutinas.length);
        Rutina selccionada = rutinas[opcion - 1];
        return selccionada; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.print(planificador);
        int indice = 0;
        indice = Utilidades.leerDiaDeLaSemana(scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null) {
            planificador.agregarEntrenamiento(indice, seleccionada);
            System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(indice));
        }


        // Inicia el proceso de planificación de entrenamientos
    }

    private void guardarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo
        String nomArchivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar las rutinas: ");
        try {
            catalogo.guardarRutinasEnArchivo(nomArchivo);
            System.out.println("Rutinas guardadas en " + nomArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    private void cargarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo
        String nombre = Utilidades.leerCadena(scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        try {
            catalogo.cargarRutinasDeArchivo(nombre, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + nombre);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
        String nombre = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(nombre);
            System.out.println("Plan semanal guardado en " + nombre);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}

