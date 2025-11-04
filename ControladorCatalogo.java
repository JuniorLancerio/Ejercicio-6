import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Gestiona la lista polimórfica de dispositivos.
public class ControladorCatalogo {
    private List<Dispositivo> catalogo;

    public ControladorCatalogo() {
        this.catalogo = new ArrayList<>();
    }

    // Carga inicial de dispositivos (simplificada y más legible)
    public void inicializarCatalogo() {
        catalogo.add(new SensorSuelo("S1", "Sensor A", 0.05, "Agro", 25.0));
        catalogo.add(new SensorSuelo("S2", "Sensor B", 0.04, "Agro", 30.0));

        catalogo.add(new EstacionMeteorologica("E1", "Estacion A", 0.10, "Meteo", 22.0, 1010.0));
        catalogo.add(new EstacionMeteorologica("E2", "Estacion B", 0.11, "Meteo", 24.0, 1012.0));

        catalogo.add(new Dron("D1", "Dron A", 1.0, "Drone", 50.0, 80));
        catalogo.add(new Dron("D2", "Dron B", 1.1, "Drone", 60.0, 70));

        catalogo.add(new ValvulaRiego("V1", "Valvula A", 0.02, "Riego", false));
        catalogo.add(new ValvulaRiego("V2", "Valvula B", 0.03, "Riego", true));

        catalogo.add(new CamaraMultiespectral("C1", "Camara A", 0.20, "Cam", "HD"));
        catalogo.add(new CamaraMultiespectral("C2", "Camara B", 0.25, "Cam", "4K"));
    }

    public List<Dispositivo> listarEquipos() {
        return new ArrayList<>(catalogo);
    }

    // Búsqueda por ID sin importar mayúsculas, minúsculas ni espacios
    public Dispositivo buscarPorId(String id) {
        if (id == null) return null;
        String normalizado = id.trim().toLowerCase();
        for (Dispositivo d : catalogo) {
            if (d.getId().trim().toLowerCase().equals(normalizado)) return d;
        }
        return null;
    }

    // Búsqueda por nombre (sin importar mayúsculas o espacios)
    public Dispositivo buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        String busq = nombre.trim().toLowerCase();
        for (Dispositivo d : catalogo) {
            if (d.getNombre() != null && d.getNombre().toLowerCase().contains(busq)) {
                return d;
            }
        }
        return null;
    }

    public List<Dispositivo> ordenarPorConsumo() {
        List<Dispositivo> copia = new ArrayList<>(catalogo);
        Collections.sort(copia);
        return copia;
    }

    public boolean agregarDispositivo(Dispositivo d) {
        if (d == null) return false;
        if (buscarPorId(d.getId()) != null) return false;
        catalogo.add(d);
        return true;
    }
}
