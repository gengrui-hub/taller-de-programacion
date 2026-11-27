public class Rutina {
    private String nombre;
    private final String[] ejercicios;
    private int numEjercicios;
    private final String[] estiramientos;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.ejercicios= new String[maxEjercicios];
        this.numEjercicios = 0;
        this.estiramientos = new String[maxEstiramientos];
        this.numEstiramientos = 0;
        // Inicialización de la rutina
    }

    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE DE LA RUTINA
    }

    public String[] getEjercicios() {
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        return ejercicios; // @todo MODIFICAR PARA DEVOLVER LOS EJERCICIOS DE LA RUTINA
    }

    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return estiramientos; // @todo MODIFICAR PARA DEVOLVER LOS ESTIRAMIENTOS DE LA RUTINA
    }

    public boolean agregarEjercicio(String ejercicio) {
        boolean resultado = false;
        if (numEjercicios < getMaxEjercicios()) {
            ejercicios[numEjercicios] = ejercicio ;
            numEjercicios++;
            resultado = true;
        }
        else System.out.print("error");
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL EJERCICIO
    }

    public boolean agregarEstiramiento(String estiramiento) {
        boolean resultado = false;
        if (numEstiramientos < getMaxEstiramientos()) {
            estiramientos[numEstiramientos] = estiramiento;
            numEstiramientos++;
            resultado = true;
        }
        else System.out.print("error");
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL ESTIRAMIENTO
    }

    public boolean ejerciciosCompletos() {
        boolean resultado = false;
        if (numEjercicios == ejercicios.length){
            resultado = true;
        }
        // Comprueba si la rutina tiene el máximo de ejercicios
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS EJERCICIOS
    }

    public boolean estiramientosCompletos() {
        boolean resultado = false;
        if (numEstiramientos == estiramientos.length){
            resultado = true;
        }
        // Comprueba si la rutina tiene el máximo de estiramientos
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS ESTIRAMIENTOS
    }

    public int numEjercicios() {

        // Devuelve el número de ejercicios de la rutina
        return numEjercicios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE EJERCICIOS
    }

    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return numEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ESTIRAMIENTOS
    }

    @Override
    public String toString() {
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        StringBuilder rutina = new StringBuilder();
        rutina.append("Rutina ").append(":").append(nombre).append("\n");
        rutina.append("Ejercicios ").append(":").append("\n");
        rutina.append("- ").append("Sentadillas ").append("3").append("x").append("12").append("\n");
        rutina.append("- ").append("Flexiones ").append("3").append("x").append("8").append("\n");
        rutina.append("Estiramiento").append("").append(":").append("\n");
        rutina.append("1").append(". ").append("Postura ").append("del ").append("niño ").append("\n");
        rutina.append("2").append(". ").append("Mariposa ").append("\n");
        return rutina.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public String toRawString() {
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo

        return null; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return 0; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE EJERCICIOS
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return 0; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE ESTIRAMIENTOS
    }
}
