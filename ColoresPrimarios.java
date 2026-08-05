import java.util.Scanner;

public class ColoresPrimarios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Lab 01 - Ejercicio #5");
        System.out.println("----------------------");

        System.out.print("Ingrese primer color: ");
        String c1 = sc.nextLine().toLowerCase();

        System.out.print("Ingrese segundo color: ");
        String c2 = sc.nextLine().toLowerCase();

        if (c1.equals("rojo") && c2.equals("azul") ||
            c1.equals("azul") && c2.equals("rojo")) {

            System.out.println("Resultado: MORADO");

        } else if (c1.equals("rojo") && c2.equals("amarillo") ||
                   c1.equals("amarillo") && c2.equals("rojo")) {

            System.out.println("Resultado: NARANJA");

        } else if (c1.equals("azul") && c2.equals("amarillo") ||
                   c1.equals("amarillo") && c2.equals("azul")) {

            System.out.println("Resultado: VERDE");

        } else if (c1.equals(c2) &&
                  (c1.equals("rojo") || c1.equals("azul") || c1.equals("amarillo"))) {

            System.out.println("Resultado: " + c1.toUpperCase());

        } else {

            System.out.println("Resultado: COLORES INVALIDOS");
        }
    }
}