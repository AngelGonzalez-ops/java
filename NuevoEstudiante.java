import java.util.Scanner;

public class NuevoEstudiante {
    public static void main(String[] args) {

        /* Pedir Nombre */
        Scanner PrimerNombre = new Scanner(System.in);
        System.out.print("Ingrese Primer Nombre: ");
        String Nombre = PrimerNombre.nextLine();

        /* Segundo Nombre */
        Scanner SegundoNombre = new Scanner(System.in);
        System.out.print("Ingrese Segundo Nombre: ");
        String Nombre2 = SegundoNombre.nextLine();

        /* Apellido */
        Scanner Apellido = new Scanner(System.in);
        System.out.print("Ingrese Apellido: ");
        String apellido = Apellido.nextLine();

        /* Fecha de nacimiento */
        Scanner FechaNacimiento = new Scanner(System.in);
        System.out.print("Ingresar fecha de nacimiento (dd/mm/aaaa): ");
        String nacimiento = FechaNacimiento.nextLine();

        /* Generar usuario */
        String usuario = apellido + "," + Nombre + " " + Nombre2;
        System.out.printf("Nombre: %s%n", usuario);

        /* Generar iniciales */
        String iniciales = "" + Nombre.substring(0, 1)
                             + Nombre2.substring(0, 1)
                             + apellido.substring(0, 1);

        iniciales = iniciales.toUpperCase();

        System.out.printf("Iniciales: %s%n", iniciales);

        /* Generar carnet */
        String carnet = iniciales + nacimiento.substring(0, 2) + nacimiento.substring(6, 10); 
        System.out.printf("Carnet: 2025-%s%n", carnet);


        String email = Nombre.substring(0,2).toLowerCase() + Nombre2.substring(0,2).toLowerCase() + apellido.toLowerCase()+ "@galileo.edu";

        System.out.printf("Email: %s%n", email);
    }
}