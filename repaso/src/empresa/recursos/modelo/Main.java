package empresa.recursos.modelo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empleado.mostrarReglasBonificacion();
        System.out.print("Ingrese nombre del empleado: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese cédula: ");
        String cedula = sc.nextLine();
        System.out.print("Ingrese salario mensual: ");
        double salario = sc.nextDouble();
        System.out.print("Ingrese años de antigüedad: ");
        int antiguedad = sc.nextInt();
        System.out.print("¿Es gerente? (true/false): ");
        boolean gerente = sc.nextBoolean();
        Empleado empleado = new Empleado(nombre, cedula, salario, antiguedad, gerente);
        empleado.generarResultado();

    }
}
