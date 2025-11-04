// Cámara que mide y registra datos.
public class CamaraMultiespectral extends Dispositivo implements IMedible, IRegistrable {
    private String resolucion;

    public CamaraMultiespectral(String id, String nombre, double consumoElectrico, String fabricante, String resolucion) {
        super(id, nombre, consumoElectrico, fabricante);
        this.resolucion = resolucion;
    }

    public String getResolucion() { return resolucion; }
    public void setResolucion(String resolucion) { this.resolucion = resolucion; }

    @Override
    public double medir() { return resolucion.length(); }

    @Override
    public void registrarDatos() { }

    // toString con ID
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", getId(), getNombre(), getFabricante(), resolucion);
    }
}
