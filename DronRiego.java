public class DronRiego extends Dispositivo implements Registrable {
    private int capacidadTanque;

    public DronRiego(String nombre, String fabricante, double consumoEnergetico, int capacidadTanque) {
        super(nombre, fabricante, consumoEnergetico);
        this.capacidadTanque = capacidadTanque;
    }

    public String registrar() {
        return "Dron de riego completó una ronda de riego de " + capacidadTanque + " litros.";
    }

    public String mostrarInfo() {
        return "Dron de Riego - " + getNombre() + " (" + getFabricante() + "), Capacidad: " + capacidadTanque + "L";
    }
}

