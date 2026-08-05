import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        boolean usuario_valido = false;
        boolean password_valido = false;

        while (usuario_valido == false || password_valido == false) {

            /* Ingreso el user */
            System.out.print("Ingrese user name: ");
            String usuario = lector.nextLine();

            /* Ingresando la password */
            System.out.print("Ingrese password: ");
            String password = lector.nextLine();

            /* Validando el username */
            if (usuario.matches("[a-z]{7,13}")) {
                usuario_valido = true;
            } else {
                usuario_valido = false;
                System.out.println("User name invalido.");
            }

            /* Validando la password */
            if (password.length() > 8
                    && password.matches(".*[A-Z].*")
                    && password.matches(".*[0-9].*")
                    && password.matches(".*[%!$@].*")
                    && !Character.isDigit(password.charAt(0))) {

                password_valido = true;

            } else {
                password_valido = false;
                System.out.println("Password invalido.");
            }

            /* Resultado */
            if (usuario_valido == true && password_valido == true) {
                System.out.println("User name y password validos.");
            } else {
                System.out.println("Ingrese nuevamente los datos.\n");
            }
        }
    }
}