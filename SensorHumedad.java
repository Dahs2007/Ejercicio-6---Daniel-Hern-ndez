public class SensorHumedad extends Dispositivo implements Medible {
    public SensorHumedad(String nombre, String fabricante, double consumoEnergetico) {
        super(nombre, fabricante, consumoEnergetico);
    }

    public double medir() {
        return 65.4;
    }

    public String mostrarInfo() {
        return "Sensor de Humedad - " + getNombre() + " (" + getFabricante() + ")";
    }
}

