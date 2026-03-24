package Tienda;

public class Producto {
    private int identificador;
    private String nombre; 
    private int precio;
    private String descripcion;

    public Producto(int identificador, String nombre,  String descripcion,int precio) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    


   @Override
    public String toString() {
        return "Producto{" + "Id=" + identificador + ", nombre=" + nombre + ", precio=" + precio + ", descripcion=" + descripcion + '}';
    }   

    



    

}
