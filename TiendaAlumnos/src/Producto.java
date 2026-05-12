public class Producto {

    // Atributos
    String nombre;
    double precio;
    int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
    }

    public double calcularValorInventario() {
        return precio * stock;
    }


    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    public boolean hayDisponibilidad() {
        return stock > 0;
    }

    public static void main(String[] args) {

        Producto producto1 = new Producto("Laptop", 15000, 5);
        Producto producto2 = new Producto("Mouse", 300, 0);
        Producto producto3 = new Producto("Teclado", 800, 10);

        System.out.println("=== ANTES DEL DESCUENTO ===");
        producto1.mostrarInfo();
        System.out.println("Valor inventario: $" + producto1.calcularValorInventario());

        if (producto1.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }

        // Aplicar descuento
        producto1.aplicarDescuento(10);

        System.out.println("\n------- DESPUÉS DEL DESCUENTO -------");
        producto1.mostrarInfo();

        System.out.println("\n----------------");

        producto2.mostrarInfo();

        if (producto2.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }

        System.out.println("\n---------------");

        producto3.mostrarInfo();

        if (producto3.hayDisponibilidad()) {
            System.out.println("Hay disponibilidad");
        } else {
            System.out.println("No hay disponibilidad");
        }
    }
}