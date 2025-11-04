import java.util.Objects;
// Clase abstracta base que representa un dispositivo genérico.
// Implementa Comparable para permitir ordenamiento por consumo eléctrico.
public abstract class Dispositivo implements Comparable<Dispositivo> {
    private String id;
    private String nombre;
    private double consumoElectrico;
    private String fabricante;

    public Dispositivo(String id, String nombre, double consumoElectrico, String fabricante) {
        this.id = id;
        this.nombre = nombre;
        this.consumoElectrico = consumoElectrico;
        this.fabricante = fabricante;
    }

    // Getters y setters (encapsulación)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getConsumoElectrico() { return consumoElectrico; }
    public void setConsumoElectrico(double consumoElectrico) { this.consumoElectrico = consumoElectrico; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    // compareTo para ordenar por consumo eléctrico (ascendente)
    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    // toString legible con información común
    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Consumo(kW): %.3f | Fabricante: %s",
                id, nombre, consumoElectrico, fabricante);
    }

    // equals por id (cada dispositivo tiene id único)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Dispositivo)) return false;
        Dispositivo other = (Dispositivo) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
