package ec.gob.beca.modelo;



public class SolicitanteBeca {
    private String nombreCompleto;
    private String cedula;
    private double promedio;
    private double ingresosFamiliares;
    private boolean tieneRecomendacion;

    public SolicitanteBeca(String nombreCompleto, String cedula, double promedio, double ingresosFamiliares, boolean tieneRecomendacion) {
        this.nombreCompleto = nombreCompleto;
        setCedula(cedula);
        setPromedio(promedio);
        setIngresosFamiliares(ingresosFamiliares);
        this.tieneRecomendacion = tieneRecomendacion;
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

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0.0 && promedio <= 10.0)
            this.promedio = promedio;
        else
            this.promedio = 0.0;
    }

    public double getIngresosFamiliares() {
        return ingresosFamiliares;
    }

    public void setIngresosFamiliares(double ingresosFamiliares) {
        if (ingresosFamiliares >= 0)
            this.ingresosFamiliares = ingresosFamiliares;
        else
            this.ingresosFamiliares = 0;
    }

    public boolean isTieneRecomendacion() {
        return tieneRecomendacion;
    }

    public void setTieneRecomendacion(boolean tieneRecomendacion) {
        this.tieneRecomendacion = tieneRecomendacion;
    }

    public boolean becaAprobada() {
        return promedio >= 8.0 && ingresosFamiliares <= 1000 && tieneRecomendacion;
    }

    public void generarResultado() {
        System.out.println("Datos del solicitante:");
        System.out.println("Nombre: " + nombreCompleto);
        System.out.println("Cédula: " + cedula);
        System.out.println("Promedio: " + promedio);
        System.out.println("Ingresos familiares: " + ingresosFamiliares);
        System.out.println("Tiene recomendación: " + tieneRecomendacion);
        if (becaAprobada())
            System.out.println("Resultado: Beca aprobada.");
        else
            System.out.println("Resultado: Beca rechazada.");
    }

    public String toString() {
        return "Nombre: " + nombreCompleto + ", Cédula: " + cedula + ", Promedio: " + promedio +
                ", Ingresos: " + ingresosFamiliares + ", Recomendación: " + tieneRecomendacion;
    }

    public static void mostrarReglasBeca() {
        System.out.println("Reglas para obtener la beca:");
        System.out.println("- Promedio mínimo: 8.0");
        System.out.println("- Ingresos familiares <= 1000");
        System.out.println("- Tener recomendación");
    }

    public int calcularHorasEstudio() {
        return 20;
    }

    public int calcularHorasEstudio(int extra) {
        return 20 + extra;
    }

}
