package empresa.inventario.modelo;

public class Producto {
    private String nombre;
    private String codigo;
    private double precio;
    private int cantidadStock;
    private boolean esPerecible;

    public Producto(String nombre, String codigo, double precio, int cantidadStock, boolean esPerecible) {
        this.nombre = nombre;
        setCodigo(codigo);
        setPrecio(precio);
        setCantidadStock(cantidadStock);
        this.esPerecible = esPerecible;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo != null && codigo.length() >= 5)
            this.codigo = codigo;
        else
            this.codigo = "Invalido";
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0)
            this.precio = precio;
        else
            this.precio = 0;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock >= 0)
            this.cantidadStock = cantidadStock;
        else
            this.cantidadStock = 0;
    }

    public boolean isEsPerecible() {
        return esPerecible;
    }

    public void setEsPerecible(boolean esPerecible) {
        this.esPerecible = esPerecible;
    }

    public boolean stockDisponible() {
        return cantidadStock > 0;
    }

    public double calcularValorTotal() {
        return precio * cantidadStock;
    }

    public double calcularValorTotal(double descuento) {
        return (precio * cantidadStock) - descuento;
    }

    public void mostrarEstado() {
        System.out.println("Datos del producto:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad en stock: " + cantidadStock);
        System.out.println("Es perecible: " + esPerecible);
        System.out.println("Stock disponible: " + stockDisponible());
        System.out.println("Valor total: " + calcularValorTotal());
        System.out.println("Valor total con descuento 10: " + calcularValorTotal(10));
    }

    public String toString() {
        return "Nombre: " + nombre + ", Código: " + codigo + ", Precio: " + precio +
                ", Cantidad: " + cantidadStock + ", Es perecible: " + esPerecible;
    }

    public static void mostrarReglasProducto() {
        System.out.println("Reglas para los productos:");
        System.out.println("- Precio");
        System.out.println("- Cantidad en stock ");
        System.out.println("- Código con longitud mínima de 5");
    }
}
