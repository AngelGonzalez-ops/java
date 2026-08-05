import java.util.Scanner;

/* Definiendo el scaer */
public class InventoryChecker {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        /* Producto ingresando */
        System.out.print("Ingrese nombre del producto: ");
        String producto = lector.nextLine();

        /* Cantidad inicial */
        System.out.print("Ingrese cantidad inicial: ");
        int Producto_total = lector.nextInt();
        int cantidad_total = Producto_total;

        /* Ciclo de ventas */
        while (Producto_total > 0) {
            System.out.print("Ingrese cantidad por vender: ");
            int vendido = lector.nextInt();
            
         /* lleganndo al 20 */
            if (vendido > Producto_total) {
                System.out.println("No hay suficiente inventario para vender esa cantidad.");
            } else {
                Producto_total = Producto_total - vendido;

                if (Producto_total < cantidad_total * 0.20) {
                    System.out.println("Debe reabastecerse de este producto pronto - le queda menos del 20%!");
                }
                /* cuando llega a 0 */
                if (Producto_total == 0) {
                    System.out.println("Inventario llegó a 0 unidades, ya no puede vender mas!");
                }
            }
        }
    }
}