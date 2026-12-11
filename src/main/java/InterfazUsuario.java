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
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        return null; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA (null si el usuario cancela)
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        // Pantalla de edición de rutina
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        // Muestra las rutinas encontradas y solicita al usuario que elija una
        return null; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA
    }

    private void planificarEntrenamientos(Scanner scanner) {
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

        String nombre = Utilidades.leerCadena(scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        try {
            catalogo.cargarRutinasDeArchivo(nombre, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + nombre);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo");
        }
    }
    // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo


    private void guardarPlanSemanal(Scanner scanner) {
        String nombre = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(nombre);
            System.out.println("Plan semanal guardado en " + nombre);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
    // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
}

