package empresa.inventario.modelo;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Producto.mostrarReglasProducto();
        System.out.print("Ingrese nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese código del producto: ");
        String codigo = sc.nextLine();
        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese cantidad en stock: ");
        int cantidad = sc.nextInt();
        System.out.print("¿Es perecible? (true/false): ");
        boolean perecible = sc.nextBoolean();
        Producto producto = new Producto(nombre, codigo, precio, cantidad, perecible);
        producto.mostrarEstado();
    }
}
