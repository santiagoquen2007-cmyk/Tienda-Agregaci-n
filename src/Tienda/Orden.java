package Tienda;

import java.util.ArrayList;
import java.util.List;

public class Orden {
private int identificador;
private List<LineaPedido> itemsPedido;



public Orden(int identificador) {
    this.identificador = identificador;
    this.itemsPedido = new ArrayList<>();
}

public int getIdentificador() {
    return identificador;
}

private void setIdentificador(int identificador) {
    this.identificador = identificador;
}       

//metodos
public void añadirItem(int identificador, int cantidad, Producto producto) {
    LineaPedido detalle = new LineaPedido(identificador, cantidad, producto);
    itemsPedido.add(detalle);


}

public int calcularTotalOrden() {
    int total = 0;
    for (LineaPedido detalle : itemsPedido) {
        total += detalle.calcularSubtotalLineaPedido();
    }
    return total;

}

public void imprimir (){
    System.out.println("------------------------------");
    System.out.println("Orden # " + identificador);
    System.out.println("------------------------------");

    for (LineaPedido detalle : itemsPedido) {
        System.out.println(detalle.toString());
    }

}





}