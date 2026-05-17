public class Producto {

    String id;
    String nombre;
    String tipo;
    String presentacion;
    double precio;
    int cantidad;
    String estado;
    String numeroLote;

    public Producto(String id, String nombre, String tipo, String presentacion,
                    double precio, int cantidad, String estado, String numeroLote) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.presentacion = presentacion;
        this.precio = precio;
        this.cantidad = cantidad;
        this.estado = estado;
        this.numeroLote = numeroLote;
    }

    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Tipo: " + tipo +
                " | Presentacion: " + presentacion +
                " | Precio: " + precio +
                " | Cantidad: " + cantidad +
                " | Estado: " + estado +
                " | Lote: " + numeroLote;
    }
}