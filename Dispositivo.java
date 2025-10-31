public abstract class Dispositivo implements Comparable<Dispositivo> {
    private static int contador = 1;
    private int id;
    private String nombre;
    private String fabricante;
    private double consumoEnergetico;

    public Dispositivo(String nombre, String fabricante, double consumoEnergetico) {
        this.id = contador++;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoEnergetico = consumoEnergetico;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoEnergetico() { return consumoEnergetico; }

    public abstract String mostrarInfo();

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoEnergetico, otro.consumoEnergetico);
    }
}

