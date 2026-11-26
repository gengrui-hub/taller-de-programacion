import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        System.out.print("Introduce un texto : ");
        s = teclado.nextLine();
        return null; // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        boolean valida = false;
        while (!valida) {
            System.out.println(mensaje + maximo + " y " + minimo);
            String linea = teclado.nextLine();
            int num = Integer.parseInt(linea.trim());
            try {
                if (num < minimo || num > maximo) {
                    do {
                        System.out.println("Introduzca un numero comprendido entre " + maximo + " y " + minimo);
                        num = Integer.parseInt(linea.trim());
                    } while (num < minimo || num > maximo);
                }
            } catch (NumberFormatException e) {
                valida = false;
            }
        }
        return 0; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla

        return 0; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }

    public static int diaSemanaAPosicion(String dia) {
        Scanner teclado = new Scanner(System.in);
        dia = teclado.nextLine();
        switch (dia) {
            case "L":
            case "l":
                System.out.println(0);
                break;
            case "M":
            case "m":
                System.out.println(1);
                break;

            case "X":
            case "x":
                System.out.println(2);
                break;
            case "J":
            case "j":
                System.out.println(3);
                break;
            case "V":
            case "v":
                System.out.println(4);
                break;
            case "S":
            case "s":
                System.out.println(5);
                break;
            case "D":
            case "d":
                System.out.println(6);
                break;
            default:
                System.out.println("-1");
        }


        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        return 0; // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {
        Scanner teclado = new Scanner(System.in);
        pos = teclado.nextInt();
        switch (pos) {
            case 0:
                System.out.println("Lunes");
                break;
            case 1:
                System.out.println("Martes");
                break;
            case 2:
                System.out.println("Miércoles");
                break;
            case 3:
                System.out.println("Jueves");
                break;
            case 4:
                System.out.println("Viernes");
                break;
            case 5:
                System.out.println("Sábado");
                break;
            case 6:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Desconocido");
        }
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        return null; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}
