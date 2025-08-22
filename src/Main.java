import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Producto> lista = new ArrayList<>();

        Producto p1 = new Producto("A001", "Mouse", 5000);
        Producto p2 = new Producto("A002", "Teclado", 8000);
        Producto p3 = new Producto("A001", "Mouse Gamer", 6000); // mismo código que p1

        // Agrego p1
        if (!lista.contains(p1)) {
            lista.add(p1);
        }

        // Agrego p2
        if (!lista.contains(p2)) {
            lista.add(p2);
        }

        // Intento agregar p3 (pero tiene mismo código que p1)
        if (!lista.contains(p3)) {
            lista.add(p3);
        }

        System.out.println("Lista de productos:");
        for (Producto p : lista) {
            System.out.println(p);
        }
    }
}
