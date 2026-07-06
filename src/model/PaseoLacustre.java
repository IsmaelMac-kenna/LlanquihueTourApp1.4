package model;

public class PaseoLacustre extends ServicioTuristico{
    //atributo
    private String tipoEmbarcacion;

    //constructor

    public PaseoLacustre(String nombre, int precio, String tipoEmbarcacion) {
        super(nombre, precio);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //get & set

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    //sobre escritura
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Paseo Lacustre | Embarcacion: " + tipoEmbarcacion);
    }
}
