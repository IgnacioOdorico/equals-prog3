import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Producto> setProductos = new HashSet<>();

        Producto p1 = new Producto("A001", "Mouse", 5000);
        Producto p2 = new Producto("A002", "Teclado", 8000);
        Producto p3 = new Producto("A001", "Mouse Gamer", 6000); // mismo código que p1

        setProductos.add(p1);
        setProductos.add(p2);
        setProductos.add(p3); // NO se agrega porque tiene mismo código que p1

        System.out.println("Productos en el HashSet:");
        for (Producto p : setProductos) {
            System.out.println(p);
        }
    }
}
