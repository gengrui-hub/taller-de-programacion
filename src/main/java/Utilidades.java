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

    public static int diaSemanaAPosicion(String dia) {
        if (dia == null){
            return -1;
        }
        switch (dia) {
            case "L":
            case "l":
                return 0;

            case "M":
            case "m":
                return 1;

            case "X":
            case "x":
                return 2;

            case "J":
            case "j":
                return 3;

            case "V":
            case "v":
                return 4;

            case "S":
            case "s":
                return 5;

            case "D":
            case "d":
                return 6;

            default:
                return -1;
        }


        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {
        switch (pos) {
            case 0:
                return "Lunes";
            case 1:
                return "Martes";
            case 2:
                return "Miércoles";

            case 3:
                return "Jueves";

            case 4:
                return "Viernes";

            case 5:
                return "Sábado";

            case 6:
                return "Domingo";

            default:
                return "Desconocido";

        }
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}
