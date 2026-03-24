import Tienda.LineaPedido;
import Tienda.Orden;
import Tienda.Producto;

public class App {
    public static void main(String[] args) throws Exception {

        Producto producto1 = new Producto(1, "Coca-Cola", "500mL", 2500);
        Producto producto2 = new Producto(2, "Pepsi", "500mL", 1500);
        Producto producto3 = new Producto(3, "Fanta", "1L", 4500);

        Orden orden1 = new Orden(1);
        orden1.añadirItem(1, 2, producto1);
        orden1.añadirItem(2, 3, producto2);
        orden1.añadirItem(3, 1, producto3);

        orden1.imprimir();
        System.out.println("------------------------------");
        System.out.println("Total de la orden: $" + orden1.calcularTotalOrden());

        
        
    }
}
