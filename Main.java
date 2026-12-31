public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("P001", "Teclado mecanico", 45.50, 10);
        Producto p2 = new Producto("P002", "Mouse inalambrico", 18.75, 25);

        p1.mostrarInformacion();
        p2.mostrarInformacion();

        // Prueba con dato invalido en un setter
        try {
            p1.setPrecio(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Precio de p1 sin cambios: $" + String.format("%.2f", p1.getPrecio()));

        // La misma validacion actua desde el constructor
        try {
            new Producto("P003", "Monitor", 0, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
