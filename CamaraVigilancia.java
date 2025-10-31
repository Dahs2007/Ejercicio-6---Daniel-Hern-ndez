public class CamaraVigilancia extends Dispositivo implements Registrable, Medible {
    private int resolucion;

    public CamaraVigilancia(String nombre, String fabricante, double consumoEnergetico, int resolucion) {
        super(nombre, fabricante, consumoEnergetico);
        this.resolucion = resolucion;
    }

    public double medir() {
        return 80.5;
    }

    public String registrar() {
        return "Cámara de vigilancia detectó movimiento.";
    }

    public String mostrarInfo() {
        return "Cámara de Vigilancia - " + getNombre() + " (" + getFabricante() + "), Resolución: " + resolucion + "p";
    }
}
