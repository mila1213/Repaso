package ec.gob.beca.modelo;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SolicitanteBeca.mostrarReglasBeca();
        System.out.print("Ingrese su nombre completo: ");
        String nombre = sc.nextLine();
        String cedula;
        System.out.print("Ingrese su cédula (10 dígitos): ");
        cedula = sc.nextLine();
        System.out.print("Ingrese su promedio: ");
        double promedio = sc.nextDouble();
        System.out.print("Ingrese sus ingresos familiares: ");
        double ingresos = sc.nextDouble();
        System.out.print("¿Tiene recomendación? (true/false): ");
        boolean recomendacion = sc.nextBoolean();
        SolicitanteBeca solicitante = new SolicitanteBeca(nombre, cedula, promedio, ingresos, recomendacion);
        solicitante.generarResultado();
        System.out.println("Horas de estudio recomendadas: " + solicitante.calcularHorasEstudio());
        System.out.println("Horas de estudio con extra 5: " + solicitante.calcularHorasEstudio(5));

    }
}
