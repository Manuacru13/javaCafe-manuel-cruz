import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner ingreso = new Scanner(System.in);
        ArrayList<String> productosDB = new ArrayList<>();

        int opcionElegida;

        System.out.println("===================================");
        System.out.println("   BIENVENIDO A JAVA COFFEE ☕  ");
        System.out.println("   Una cafeteria con codigos    ");
        System.out.println("===================================");

        while (true) {
            // 1.muestro opciones
            System.out.println("1) Agregar producto");
            System.out.println("2) Listar productos");
            System.out.println("3) Buscar / Actualizar producto");
            System.out.println("4) Eliminar producto");
            System.out.println("5) Crear pedido");
            System.out.println("6) Listar pedidos");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opción: ");

            opcionElegida = ingreso.nextInt();

            // 2.creo las funciones para cada opcion

            //todo: cambiar por swicth
            if (opcionElegida > 1 & opcionElegida < 7 ) {
                System.out.println("ingreso invalido, ingrese un opcion correcta!");
                break;//corta el ciclo
            } else if (opcionElegida == 1) {
                agregarProducto(productosDB);
            } else if (opcionElegida == 2) {
                listarProductos(productosDB);
            }

        }
    }
}
//opcion 1
public static void agregarProducto(ArrayList<String> productos){
    Scanner ingreso = new Scanner(System.in);
    System.out.println("Cargue los datos del nuevo producto..");
    System.out.println("Ingrese el nombre: ");
    String nombre = ingreso.nextLine();
    System.out.println("Ingrese el precio: ");
    double precio = ingreso.nextDouble();
    System.out.println("Ingrese la cantidad en stock");
    int cantidad = ingreso.nextInt();

    productos.add(nombre);
    productos.add(precio);
    productos.add(cantidad);

    System.out.println("Se creo el producto correctamente!!");
    pausa();
}
//opcion 2
public static void listarProductos(ArrayList<String> productos){
    for (String producto : productos){
        System.out.println(producto);
    }
    pausa();
}

public static void pausa (){
    Scanner ingreso = new Scanner(System.in);
    System.out.println("pulsa ENTER para continuar..");
    ingreso.nextLine();
    // todo: limpiar la pantalla de la consola
}
