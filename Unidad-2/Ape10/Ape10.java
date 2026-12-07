import java.util.Scanner;
public class Ape10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Precios de los productos
        float precioCafe = 1.50f;
        float precioSandwich = 2.50f;
        float precioJugo = 2.00f;
        // Aquí se va sumando lo que paga cada cliente
        float totalRecaudado = 0;
        System.out.print("Cantidad de clientes a atender: ");
        int cantidadClientes = sc.nextInt();
        sc.nextLine(); // limpia el salto de línea
        for (int i = 1; i <= cantidadClientes; i++) {
            System.out.println("Cliente " + i);
            System.out.print("Nombre del cliente: ");
            String nombre = sc.nextLine();
            // Se pide el producto hasta que el número sea 1, 2 o 3
            System.out.println("Productos: 1 = Cafe, 2 = Sandwich, 3 = Jugo natural");
            System.out.print("Tipo de producto: ");
            int tipo = sc.nextInt();
            while (tipo < 1 || tipo > 3) {
                System.out.println("Error: producto invalido. Debe ser 1, 2 o 3.");
                System.out.print("Tipo de producto: ");
                tipo = sc.nextInt();
            }
            // Se pide la cantidad hasta que sea mayor que 0
            System.out.print("Cantidad de productos: ");
            int cantidad = sc.nextInt();
            while (cantidad < 1) {
                System.out.println("Error: la cantidad debe ser al menos 1.");
                System.out.print("Cantidad de productos: ");
                cantidad = sc.nextInt();
            }
            sc.nextLine(); // limpia el salto de línea otra vez
            // Según el producto elegido se calcula el valor a pagar
            float valorPagar;
            String nombreProducto;
            if (tipo == 1) {
                nombreProducto = "Cafe";
                valorPagar = precioCafe * cantidad;
            } else if (tipo == 2) {
                nombreProducto = "Sandwich";
                valorPagar = precioSandwich * cantidad;
            } else {
                nombreProducto = "Jugo natural";
                valorPagar = precioJugo * cantidad;
            }
            System.out.println(nombre + " compro " + cantidad + " de " + nombreProducto);
            System.out.printf("Valor a pagar: $%.2f%n", valorPagar);
            // Se suma al total del día
            totalRecaudado = totalRecaudado + valorPagar;
        }
        System.out.printf("Total recaudado: $%.2f%n", totalRecaudado);
        sc.close();
    }
}