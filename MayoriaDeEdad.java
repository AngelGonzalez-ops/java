import java.util.Scanner;
import java.time.LocalDate;

public class MayoriaDeEdad {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese dia de nacimiento: ");
        int d = entrada.nextInt();

        System.out.print("Ingrese mes de nacimiento (1-12): ");
        int m = entrada.nextInt();

        System.out.print("Ingrese año de nacimiento: ");
        int a = entrada.nextInt();

        LocalDate fecha = LocalDate.now();

        int edad = fecha.getYear() - a;

        if (fecha.getMonthValue() < m) {
            edad--;
        } else if (fecha.getMonthValue() == m && fecha.getDayOfMonth() < d) {
            edad--;
        }

        System.out.println("Edad: " + edad + " años");

        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        } else {
            System.out.println("Es menor de edad");
        }
    }
}