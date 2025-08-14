import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static final String[] colores = {
            "negro", "marron", "rojo", "naranja", "amarillo",
            "verde", "azul", "violeta", "gris", "blanco", "oro", "plata"
    };

    //  Validar color     ----------------------------------------------------------------------------
    public static boolean validarColor(String colorBanda) {
        for (String color : colores) {
            if (colorBanda.equals(color)) {
                return true;   //AL PRIMEO QUE ENCUENTRE DEVUELVE TRUE
            }
        }
        return false; //SINO ENCONTRO NIGUNO DE LA LISTA DEVUELVE FALSE
    }

    //  Valor del color     ----------------------------------------------------------------------------
    public static int valorBanda(String colorBanda){
        int valor = 0;
        for (int i= 0; i< colores.length; i++){
            if (colorBanda.equals(colores[i])){
                valor = i;
                break;
            }
        }
        return valor;
    }

    public static int valorResistencia(int n_banda, String banda){
        return switch (n_banda) {
            case 1 -> valorBanda(banda) * 10;
            case 2 -> valorBanda(banda);
            case 3 -> (int) Math.pow(10, valorBanda(banda));
            default -> 0;
        };
    }
    public static double valorTolerancia(String banda) {
        return switch (valorBanda(banda)) {
            case 1 -> 1.0;
            case 2 -> 2.0;
            case 5 -> 0.5;
            case 6 -> 0.25;
            case 7 -> 0.1;
            case 8 -> 0.05;
            case 10 -> 5.0;
            case 11 -> 10.0;
            default -> 0.0;
        };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean validar;
        int n_banda = 0;
        int valor = 0;
        double tolerancia = 0;
        ArrayList<String> coloresResistencia = new ArrayList<>();

        do {
            System.out.print("Ingresa el color nº " + (n_banda + 1) +": ");
            String color = scanner.nextLine().toLowerCase();
            validar = validarColor(color);

            if (validar){
                n_banda++;
                coloresResistencia.add(color);

                if (n_banda < 3) {
                    valor += valorResistencia(n_banda, color); // sumamos las dos primeras bandas
                } else if (n_banda == 3){
                    valor *= valorResistencia(n_banda, color); // multiplicamos en la tercera
                } else {
                    tolerancia = valorTolerancia(color);
                }
            } else {
                System.out.println("El color que ingresaste no es válido\n");
            }

        } while (n_banda < 4);

        System.out.printf("La resistencia con colores %s es igual a %d Ω con tolerancia ±%.2f%%", coloresResistencia, valor, tolerancia);
        scanner.close();
    }
}