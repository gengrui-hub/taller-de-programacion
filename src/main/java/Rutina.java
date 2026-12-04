import java.lang.reflect.Array;
import java.util.Arrays;

public class Rutina {
    private String nombre;
    private final String[] ejercicios;
    private int numEjercicios;
    private final String[] estiramientos;
    private int numEstiramientos;

    /**
     * @param nombre
     * @param maxEjercicios
     * @param maxEstiramientos
     */
    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.ejercicios= new String[maxEjercicios];
        this.numEjercicios = 0;
        this.estiramientos = new String[maxEstiramientos];
        this.numEstiramientos = 0;
        // Inicialización de la rutina
    }

    /**
     * @return
     */
    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE DE LA RUTINA
    }

    /**
     * @return
     */
    public String[] getEjercicios() {
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        return Arrays.copyOf(ejercicios,numEjercicios); // @todo MODIFICAR PARA DEVOLVER LOS EJERCICIOS DE LA RUTINA
    }

    /**
     * @return
     */
    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return Arrays.copyOf(estiramientos,numEstiramientos); // @todo MODIFICAR PARA DEVOLVER LOS ESTIRAMIENTOS DE LA RUTINA
    }

    /**
     * @param ejercicio
     * @return
     */
    public boolean agregarEjercicio(String ejercicio) {
        boolean resultado = false;
        if (numEjercicios < getMaxEjercicios()) {
            ejercicios[numEjercicios] = ejercicio ;
            numEjercicios++;
            resultado = true;
        }
        else System.out.print("No se pueden añadir más ejercicios.\n");
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL EJERCICIO
    }

    /**
     * @param estiramiento
     * @return
     */
    public boolean agregarEstiramiento(String estiramiento) {
        boolean resultado = false;
        if (numEstiramientos < getMaxEstiramientos()) {
            estiramientos[numEstiramientos] = estiramiento;
            numEstiramientos++;
            resultado = true;
        }
        else System.out.print("No se pueden añadir más estiramientos.\n");
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL ESTIRAMIENTO
    }

    /**
     * @return
     */
    public boolean ejerciciosCompletos() {
        boolean resultado = false;
        if (numEjercicios == ejercicios.length){
            resultado = true;
        }
        // Comprueba si la rutina tiene el máximo de ejercicios
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS EJERCICIOS
    }

    /**
     * @return
     */
    public boolean estiramientosCompletos() {
        boolean resultado = false;
        if (numEstiramientos == estiramientos.length){
            resultado = true;
        }
        // Comprueba si la rutina tiene el máximo de estiramientos
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS ESTIRAMIENTOS
    }

    /**
     * @return
     */
    public int numEjercicios() {

        // Devuelve el número de ejercicios de la rutina
        return numEjercicios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE EJERCICIOS
    }

    /**
     * @return
     */
    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return numEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ESTIRAMIENTOS
    }

    /**
     * @return
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:").append("\n");
        for (int i = 0; i < numEjercicios; i++) {
            sb.append("- ").append(ejercicios[i]).append("\n");
        }
        sb.append("Estiramientos:\n");
        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(i+1).append(". ").append(estiramientos[i]).append("\n");
        }
        return sb.toString();
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    /**
     * @return
     */
    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");
        for (int i = 0; i < numEjercicios; i++) {
            sb.append(ejercicios[i]).append("\n");
        }
        sb.append("ESTIRAMIENTOS\n");
        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(estiramientos[i]).append("\n");
        }
        sb.append("=====\n");
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        return sb.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    /**
     * @return
     */
    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return ejercicios.length; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE EJERCICIOS
    }

    /**
     * @return
     */
    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return estiramientos.length; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE ESTIRAMIENTOS
    }
}
