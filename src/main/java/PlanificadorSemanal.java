import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanificadorSemanal {
    private Rutina[] planificador;

    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
        this.planificador = new Rutina[7];
    }

    /**
     * @param dia
     * @param rutina
     */
    public void agregarEntrenamiento(int dia, Rutina rutina) {
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
        if (dia >= 0 && dia <= 6) {
            planificador[dia] = rutina;
        }
    }

    /**
     * @return
     */
    @Override
    public String toString() {
        int mayor = 0;
        for (int i = 0; i < planificador.length; i++) {
            mayor = Math.max(mayor,Utilidades.posicionADiaSemana(i).length());
        }
        for (int i = 0; i < planificador.length; i++) {
            if (planificador[i] != null) {
                mayor = Math.max(mayor, planificador[i].getNombre().length());
            }
        }
        int ancho = mayor+1;
        String separador = "-".repeat(planificador.length * (ancho + 1));
        StringBuilder sb = new StringBuilder();
        sb.append(separador).append("\n");
        for (int i = 0; i < planificador.length; i++) {
            sb.append(" ").append(Utilidades.posicionADiaSemana(i)).append(" ".repeat(ancho-Utilidades.posicionADiaSemana(i).length()));
        }
        sb.append("\n");
        sb.append(separador).append("\n");

        for (int i = 0; i < planificador.length; i++) {
            String nomRutina;
            if (planificador[i] == null){
                nomRutina = "";
            } else {
                nomRutina = planificador[i].getNombre();
            }
            sb.append(" ").append(nomRutina).append(" ".repeat(ancho-nomRutina.length()));
        }
        sb.append("\n");
        sb.append(separador).append("\n");
        sb.append("\n");
        // Devuelve una representación en forma de tabla del planificador semanal
        return sb.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }
    /**
     * @param nombreArchivo
     * @throws IOException
     */
    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        // Guarda el planificador semanal en un archivo de texto
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < planificador.length; i++) {
            String texto;
            if (planificador[i] == null){
                texto = "Descanso";
            } else {
                texto = planificador[i].getNombre();
            }
            sb.append(Utilidades.posicionADiaSemana(i)).append(":").append(" ").append(texto).append("\n");
        }    
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
    }
}

