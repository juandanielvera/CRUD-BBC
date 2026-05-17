import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static CrudProducto crud = new CrudProducto();

    public static void main(String[] args) {

        // Datos iniciales
        crud.crearProducto(new Producto("P001", "BBC Rubia", "Rubia", "Botella", 9000, 20, "Disponible", "L001"));
        crud.crearProducto(new Producto("P002", "BBC Roja", "Roja", "Botella", 10000, 15, "Disponible", "L002"));

        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println(" CRUD PRODUCTO BBC");
            System.out.println("==============================");
            System.out.println("1. Crear producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Consultar producto");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Digite una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                crear();
            } else if (opcion == 2) {
                crud.listarProductos();
            } else if (opcion == 3) {
                consultar();
            } else if (opcion == 4) {
                actualizar();
            } else if (opcion == 5) {
                eliminar();
            } else if (opcion == 0) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public static void crear() {
        System.out.println("\n--- CREAR PRODUCTO ---");

        System.out.print("ID producto: ");
        String id = sc.nextLine();

        System.out.print("Nombre producto: ");
        String nombre = sc.nextLine();

        System.out.print("Tipo cerveza: ");
        String tipo = sc.nextLine();

        System.out.print("Presentacion: ");
        String presentacion = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Cantidad disponible: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        System.out.print("Numero de lote: ");
        String lote = sc.nextLine();

        if (nombre.equals("") || precio <= 0 || cantidad < 0) {
            System.out.println("Datos invalidos. No se creo el producto.");
        } else {
            Producto p = new Producto(id, nombre, tipo, presentacion, precio, cantidad, estado, lote);
            crud.crearProducto(p);
        }
    }

    public static void consultar() {
        System.out.println("\n--- CONSULTAR PRODUCTO ---");

        System.out.print("Digite ID del producto: ");
        String id = sc.nextLine();

        crud.consultarProducto(id);
    }

    public static void actualizar() {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");

        System.out.print("Digite ID del producto a actualizar: ");
        String id = sc.nextLine();

        Producto existe = crud.buscarProducto(id);

        if (existe == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Nuevo tipo: ");
        String tipo = sc.nextLine();

        System.out.print("Nueva presentacion: ");
        String presentacion = sc.nextLine();

        System.out.print("Nuevo precio: ");
        double precio = sc.nextDouble();

        System.out.print("Nueva cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo estado: ");
        String estado = sc.nextLine();

        System.out.print("Nuevo numero de lote: ");
        String lote = sc.nextLine();

        if (nombre.equals("") || precio <= 0 || cantidad < 0) {
            System.out.println("Datos invalidos. No se actualizo el producto.");
        } else {
            crud.actualizarProducto(id, nombre, tipo, presentacion, precio, cantidad, estado, lote);
        }
    }

    public static void eliminar() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        System.out.print("Digite ID del producto: ");
        String id = sc.nextLine();

        crud.eliminarProducto(id);
    }
}