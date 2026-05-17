import java.util.ArrayList;

public class CrudProducto {

    ArrayList<Producto> productos = new ArrayList<>();

    public void crearProducto(Producto p) {
        productos.add(p);
        System.out.println("Producto creado correctamente.");
    }

    public void listarProductos() {
        if (productos.size() == 0) {
            System.out.println("No hay productos registrados.");
        } else {
            System.out.println("\n--- LISTA DE PRODUCTOS BBC ---");
            for (int i = 0; i < productos.size(); i++) {
                System.out.println((i + 1) + ". " + productos.get(i));
            }
        }
    }

    public Producto buscarProducto(String id) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).id.equalsIgnoreCase(id)) {
                return productos.get(i);
            }
        }
        return null;
    }

    public void consultarProducto(String id) {
        Producto p = buscarProducto(id);

        if (p == null) {
            System.out.println("Producto no encontrado.");
        } else {
            System.out.println("Producto encontrado:");
            System.out.println(p);
        }
    }

    public void actualizarProducto(String id, String nombre, String tipo,
        String presentacion, double precio,
        int cantidad, String estado, String numeroLote) {

        Producto p = buscarProducto(id);

        if (p == null) {
            System.out.println("No se puede actualizar. Producto no encontrado.");
        } else {
            p.nombre = nombre;
            p.tipo = tipo;
            p.presentacion = presentacion;
            p.precio = precio;
            p.cantidad = cantidad;
            p.estado = estado;
            p.numeroLote = numeroLote;

            System.out.println("Producto actualizado correctamente.");
        }
    }

    public void eliminarProducto(String id) {
        Producto p = buscarProducto(id);

        if (p == null) {
            System.out.println("No se puede eliminar. Producto no encontrado.");
        } else {
            productos.remove(p);
            System.out.println("Producto eliminado correctamente.");
        }
    }
}