import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        System.out.print(s);
        String linea = teclado.nextLine();
        return linea; // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    /**
     * @param teclado
     * @param mensaje
     * @param minimo
     * @param maximo
     * @return
     */
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        int num = minimo - 1;
        boolean valida = false;
        while (!valida) {
            System.out.print(mensaje);
            String linea = teclado.nextLine();
            try {
                num = Integer.parseInt(linea.trim());
                valida = num <= maximo && num >= minimo;
            } catch (NumberFormatException e) {
                valida = false;
            }
        }
        return num; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    /**
     * @param teclado
     * @param mensaje
     * @return
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        int pos = -1;
        while (pos == -1) {
            String linea = leerCadena(teclado, mensaje);
            pos = diaSemanaAPosicion(linea);
        }
        return pos; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }

    /**
     * @param dia
     * @return
     */
    public static int diaSemanaAPosicion(String dia) {
        if (dia == null) {
            return -1;
        }
        int pos = 0;
        switch (dia) {
            case "L":
            case "l":
                pos = 0;
                break;

            case "M":
            case "m":
                pos = 1;
                break;

            case "X":
            case "x":
                pos = 2;
                break;
            case "J":
            case "j":
                pos = 3;
                break;
            case "V":
            case "v":
                pos = 4;
                break;
            case "S":
            case "s":
                pos = 5;
                break;
            case "D":
            case "d":
                pos = 6;
                break;
            default:
                pos = -1;
        }
        return pos;


        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    /**
     * @param pos
     * @return
     */
    public static String posicionADiaSemana(int pos) {
        String dia = null;
        switch (pos) {
            case 0:
                dia = "Lunes";
                break;
            case 1:
                dia = "Martes";
                break;
            case 2:
                dia = "Miércoles";
                break;

            case 3:
                dia = "Jueves";
                break;

            case 4:
                dia = "Viernes";
                break;

            case 5:
                dia = "Sábado";
                break;

            case 6:
                dia = "Domingo";
                break;

            default:
                dia = "Desconocido";

        }
        return dia;
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
    //sb
}
