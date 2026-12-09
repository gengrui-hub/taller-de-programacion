import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class CatalogoDeRutinas {
    private Rutina[] catalogo;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        // Inicialización del catálogo de rutinas
        this.catalogo = new Rutina[maxRutinasEnCatalogo];
        this.numRutinas = 0;
    }

    /**
     * @param rutina
     * @return
     */
    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean resultado = false;
        if (rutina == null) {
            resultado = false;
        } else if (catalogoCompleto()) {
            System.out.print("No se pueden añadir más rutinas.");
        } else {
            catalogo[numRutinas] = rutina;
            numRutinas++;
            resultado = true;
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    /**
     * @param texto
     * @return
     */
    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        int contador = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (catalogo[i] != null && catalogo[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                contador++;
            }
        }
        Rutina[] resultado = new Rutina[contador];
        int pos = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (catalogo[i] != null && catalogo[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado[pos] = catalogo[i];
                pos++;
            }
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    /**
     * @param nombreArchivo
     * @throws IOException
     */
    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numRutinas; i++) {
            sb.append(catalogo[i].toRawString());
        }
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
    }

    /**
     * @param nombreArchivo
     * @param maxEjercicios
     * @param maxEstiramientos
     * @throws IOException
     */
    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8))) {
            Rutina r = null;
            boolean enEstiramientos = false;
            String linea = br.readLine();
            while (linea != null && !catalogoCompleto()) {
                if (linea.isBlank()) {
                } else if (r == null) {
                    r = new Rutina(linea, maxEjercicios, maxEstiramientos);
                    enEstiramientos = false;
                } else if (linea.equals("ESTIRAMIENTOS")) {
                    enEstiramientos = true;
                } else if (linea.equals("=====")) {
                    agregarRutina(r);
                    r = null;
                } else if (enEstiramientos) {
                    r.agregarEstiramiento(linea);
                } else {
                    r.agregarEjercicio(linea);
                }
                linea = br.readLine();
            }
        }
    }

    /**
     * @return
     */
    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        boolean resultado = false;
        if (numRutinas == catalogo.length) {
            resultado = true;
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

    /**
     * @return
     */
    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinas; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    /**
     * @param seleccionada
     */
    public void eliminarRutina(Rutina seleccionada) {
        int pos = -1;
        for (int i = 0; i < numRutinas; i++) {
            if (catalogo[i] == seleccionada) {
                pos = i;
            }
        }
        if (pos != -1) {
            for (int i = pos; i < numRutinas-1; i++) {

                catalogo[i] = catalogo[i + 1];
            }
            numRutinas--;
            catalogo[numRutinas] = null;
            // Elimina una rutina del catálogo
        }
    }
}
