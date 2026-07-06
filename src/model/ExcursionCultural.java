package model;

public class ExcursionCultural extends ServicioTuristico{
    //
    private String lugarHistorico;

    //

    public ExcursionCultural(String nombre, int precio, String lugarHistorico) {
        super(nombre, precio);
        this.lugarHistorico = lugarHistorico;
    }
    //

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }
    //
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Excursion Cultural | Lugar Historico: " + lugarHistorico);
    }
}
