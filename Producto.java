package ProyectoIntegrador;
public class Producto {

    // Atributos del producto
    private int codigo;
    private String nombre;
    private double precio;

    // Constructor para inicializar los datos del producto
    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Regresa el codigo del producto
    public int getCodigo() {
        return codigo;
    }

    // Regresa el nombre del producto
    public String getNombre() {
        return nombre;
    }

    // Regresa el precio del producto
    public double getPrecio() {
        return precio;
    }

    // Convierte los datos del producto en una cadena de texto
    @Override
    public String toString() {
        return "Producto [Codigo=" + codigo + ", Nombre=" + nombre  + ", Precio=$" + precio + "]";
    }
}

