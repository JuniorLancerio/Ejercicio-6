// Dron que puede medir, ejecutar acciones y registrar datos.
public class Dron extends Dispositivo implements IMedible, IAccionable, IRegistrable {
    private double altitud;
    private int bateria;

    public Dron(String id, String nombre, double consumoElectrico, String fabricante, double altitud, int bateria) {
        super(id, nombre, consumoElectrico, fabricante);
        this.altitud = altitud;
        this.bateria = bateria;
    }

    public double getAltitud() { return altitud; }
    public void setAltitud(double altitud) { this.altitud = altitud; }

    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }

    @Override
    public double medir() { return altitud; }

    @Override
    public void ejecutarAccion() {
        if (bateria > 0) bateria = Math.max(0, bateria - 5);
    }

    @Override
    public void registrarDatos() { }

    // toString detallado
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (batería %d%%)", getId(), getNombre(), getFabricante(), bateria);
    }
}
