import java.util.Scanner;

public class CalculadoraPrecio {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Lab 01 - Ejercicio #4");
        System.out.println("-----------------------");

        System.out.print("Ingrese cantidad de articulos a comprar: ");
        int num = sc.nextInt();

        double p;

        if (num >= 0 && num <= 11) {
            p = 50;
        } else if (num <= 23) {
            p = 45;
        } else if (num <= 59) {
            p = 40;
        } else {
            p = 32;
        }

        double t = num * p;

        System.out.println("Precio: Q" + p);
        System.out.println("Total a pagar: Q" + t);
    }
}