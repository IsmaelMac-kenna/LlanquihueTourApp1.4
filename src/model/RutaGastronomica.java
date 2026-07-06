package model;

public class RutaGastronomica extends ServicioTuristico {
    //atributo
    private String especialidad;

    //

    public RutaGastronomica(String nombre, int precio, String especialidad) {
        super(nombre, precio);
        this.especialidad = especialidad;
    }
    //

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    //generamos la sobre escritura
    @Override //public void de servicioturistico
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Gatronomico | Especialidad: " + especialidad);

    }
}
