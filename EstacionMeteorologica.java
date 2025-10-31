public class EstacionMeteorologica extends Dispositivo implements Medible, Registrable {
    public EstacionMeteorologica(String nombre, String fabricante, double consumoEnergetico) {
        super(nombre, fabricante, consumoEnergetico);
    }

    public double medir() {
        return 22.8;
    }

    public String registrar() {
        return "Estación meteorológica registró cambios climáticos.";
    }

    public String mostrarInfo() {
        return "Estación Meteorológica - " + getNombre() + " (" + getFabricante() + ")";
    }
}

