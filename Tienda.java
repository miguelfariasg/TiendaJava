import java.util.ArrayList;

class Producto {
    String nombre;
    String categoria;
    double precio;
    int cantidad;

    // Constructor
    public Producto(String nombre, String categoria, double precio, int cantidad) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Método que puede ser sobrescrito (polimorfismo)
    public double calcularPrecioFinal() {
        return precio * cantidad;
    }

    public void mostrarInfo() {
        System.out.println(nombre + " (" + categoria + ") - Precio: $" + precio + " x " + cantidad);
    }
}

// Clase hija que hereda de Producto
class ProductoDescuento extends Producto {
    double descuento; // porcentaje

    public ProductoDescuento(String nombre, String categoria, double precio, int cantidad, double descuento) {
        super(nombre, categoria, precio, cantidad);
        this.descuento = descuento;
    }

    // Sobrescritura del método (polimorfismo)
    @Override
    public double calcularPrecioFinal() {
        double total = super.calcularPrecioFinal();
        return total - (total * descuento / 100);
    }
}

public class Tienda {
    public static void main(String[] args) {
        // Lista de productos
        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Manzanas", "Frutas", 2.5, 4));
        productos.add(new ProductoDescuento("Leche", "Lácteos", 3.0, 2, 10)); // 10% de descuento

        // Mostrar información
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("Precio final: $" + p.calcularPrecioFinal());
            System.out.println("------------------------");
        }
    }
}
