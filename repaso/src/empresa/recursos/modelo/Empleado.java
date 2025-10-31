package empresa.recursos.modelo;

public class Empleado {
    private String nombreCompleto;
    private String cedula;
    private double salarioMensual;
    private int añosAntiguedad;
    private boolean esGerente;

    public Empleado(String nombreCompleto, String cedula, double salarioMensual, int añosAntiguedad, boolean esGerente) {
        this.nombreCompleto = nombreCompleto;
        setCedula(cedula);
        setSalarioMensual(salarioMensual);
        setAñosAntiguedad(añosAntiguedad);
        this.esGerente = esGerente;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula != null && cedula.length() == 10)
            this.cedula = cedula;
        else
            this.cedula = "Invalida";
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual >= 500)
            this.salarioMensual = salarioMensual;
        else
            this.salarioMensual = 500;
    }

    public int getAñosAntiguedad() {
        return añosAntiguedad;
    }

    public void setAñosAntiguedad(int añosAntiguedad) {
        if (añosAntiguedad >= 0)
            this.añosAntiguedad = añosAntiguedad;
        else
            this.añosAntiguedad = 0;
    }

    public boolean isEsGerente() {
        return esGerente;
    }

    public void setEsGerente(boolean esGerente) {
        this.esGerente = esGerente;
    }

    public boolean puedeRecibirBonificacion() {
        return salarioMensual < 3000 || añosAntiguedad >= 5;
    }

    public double calcularBonificacion() {
        return salarioMensual * 0.10;
    }

    public double calcularBonificacion(double extra) {
        return salarioMensual * 0.10 + extra;
    }

    public void generarResultado() {
        System.out.println("Datos del empleado:");
        System.out.println("Nombre: " + nombreCompleto);
        System.out.println("Cédula: " + cedula);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("Años de antigüedad: " + añosAntiguedad);
        System.out.println("Es gerente: " + esGerente);

        if (puedeRecibirBonificacion()) {
            System.out.println("Resultado: Bonificación aprobada.");
            System.out.println("Bonificación mensual: " + calcularBonificacion());
            System.out.println("Bonificación con extra 50: " + calcularBonificacion(50));
        } else {
            System.out.println("Resultado: Bonificación no aprobada.");
        }
    }

    public String toString() {
        return "Nombre: " + nombreCompleto + ", Cédula: " + cedula + ", Salario: " + salarioMensual +
                ", Antigüedad: " + añosAntiguedad + ", Es gerente: " + esGerente;
    }

    public static void mostrarReglasBonificacion() {
        System.out.println("Reglas para recibir bonificación:");
        System.out.println("- Salario menor a 3000 o años de antigüedad >= 5");
    }
}
