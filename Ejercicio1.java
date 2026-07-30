import java.util.*;

/* Deberia se "Ejercicio" para que pueda compilar */
public class Ejercicio1 {

    /* Se agregaron [] a String */
    public static void main(String[] args) {
        /* se le agrego el punto y coma */
        Scanner input = new Scanner(System.in);

        System.out.println("Lab 01 - Ejercicio #1");
        System.out.println("----------------------");
        System.out.print("Ingrese un número entero: ");
        int n = input.nextInt();

        Random rand = new Random();
        int x = rand.nextInt(10) + 1;
        int y = rand.nextInt(5) + 1;

        System.out.println("Número ingresado: " + n);
        System.out.println("Primer número aleatorio: " + x);
        System.out.println("Segundo número aleatorio: " + y);

        int suma = n + x + y;
        int producto = n * x * y;
        double promedio = n + x + y / 3;

        System.out.println("Suma total: " + suma);
        System.out.println("Producto total: " + producto);
        System.out.println("Promedio: " + promedio);
    }
}