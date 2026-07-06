package ui;

import data.GestorServicio;
import model.ServicioTuristico;

public class Main {
    public static void main (String[]arg){
        GestorServicio gestor = new GestorServicio();
        gestor.cargarServicios();

        System.out.println("******* CATALOGO POLIMORFISMO LLANQUIHUE TOUR APP*******");


        //RECORRIDO USANDO UN BUCLE FOR-EACH
        // SE LLAMA AL METODO DESDE LA REFERENCIA DE SUPERCLASE
        for (ServicioTuristico s : gestor.getLista()){
            s.mostrarInformacion(); //he aqui el polomorfismo
        }
    }
}
