// Sensor de suelo que implementa IMedible.
public class SensorSuelo extends Dispositivo implements IMedible {
    private double humedad;

    public SensorSuelo(String id, String nombre, double consumoElectrico, String fabricante, double humedad) {
        super(id, nombre, consumoElectrico, fabricante);
        this.humedad = humedad;
    }

    public double getHumedad() { return humedad; }
    public void setHumedad(double humedad) { this.humedad = humedad; }

    @Override
    public double medir() {
        return humedad;
    }
    // toString detallado
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%.1f%% humedad)", getId(), getNombre(), getFabricante(), humedad);
    }
}
