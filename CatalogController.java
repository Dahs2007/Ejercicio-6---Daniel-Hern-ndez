import java.util.ArrayList;
import java.util.Collections;

public class CatalogController {
    private ArrayList<Dispositivo> lista;

    public CatalogController() {
        lista = new ArrayList<>();
        init();
    }

    private void init() {
        lista.add(new SensorHumedad("Humedad Norte", "AgroSense", 5.3));
        lista.add(new EstacionMeteorologica("Clima Central", "EcoTech", 12.1));
        lista.add(new DronRiego("Dron AquaOne", "SkyGrow", 48.7, 20));
        lista.add(new CamaraVigilancia("Camara Vigilante", "SafeFarm", 7.2, 1080));
    }

    public ArrayList<Dispositivo> getLista() {
        return new ArrayList<>(lista);
    }

    public Dispositivo buscarPorId(int id) {
        for (Dispositivo d : lista) if (d.getId() == id) return d;
        return null;
    }

    public Dispositivo buscarPorNombre(String nombre) {
        for (Dispositivo d : lista) if (d.getNombre().equalsIgnoreCase(nombre)) return d;
        return null;
    }

    public void ordenarAsc() {
        Collections.sort(lista);
    }
}

