package model;

public class ServicioTuristico {
//atributos
    protected String nombre;
    protected int precio;

    //constructor

    public ServicioTuristico(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // get y set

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

    //metodo base para aplicar polimorfismo
    public void mostrarInformacion(){
        System.out.println("servicio "+ nombre + " | precio $ " + precio );
    }

}
