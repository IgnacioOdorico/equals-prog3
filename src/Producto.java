import java.util.Objects;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // mismo objeto en memoria
        if (obj == null || getClass() != obj.getClass()) return false; // null o clase distinta

        Producto producto = (Producto) obj;
        return Objects.equals(codigo, producto.codigo); // igualdad por código
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo); // coherencia con equals
    }

    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', nombre='" + nombre + "', precio=" + precio + "}";
    }
}
