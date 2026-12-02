import java.io.IOException;
import java.util.Locale;

public class CatalogoDeRutinas {
    private String[] catalogo;
    private Rutina[] rutinas;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        // Inicialización del catálogo de rutinas
        this.catalogo = new String[maxRutinasEnCatalogo];
        this.numRutinas = 0;
    }

    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean resultado = false;
        if (rutina == null) {
            resultado = false;
        } else if (catalogoCompleto()) {
            System.out.print("No se pueden añadir más rutinas.");
        } else {
            catalogo[numRutinas + 1] = String.valueOf(rutina);
            numRutinas++;
            resultado = true;
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        int contador = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                contador++;
            }
        }
        Rutina[] resultado = new Rutina[contador];
        int pos = 0;
        for (int i = 0; i <= resultado.length; i++) {
            if (catalogo[i].toLowerCase().contains(texto.toLowerCase())) {
                resultado[pos] = rutinas[i];
                pos++;
            }
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        boolean resultado = false;
        if (catalogo[catalogo.length - 1] != null) {
            resultado = true;
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinas; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    public void eliminarRutina(Rutina seleccionada) {
        int pos = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] == seleccionada) {
                pos = i;
            }
        }
        for (int i = pos; i < numRutinas; i++) {
            rutinas[i] = rutinas[i + 1];
        }
        numRutinas--;
        rutinas[numRutinas] = null;
        // Elimina una rutina del catálogo
    }

}
