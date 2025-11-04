// Estación meteorológica que mide y registra datos.
public class EstacionMeteorologica extends Dispositivo implements IMedible, IRegistrable {
    private double temperatura;
    private double presion;

    public EstacionMeteorologica(String id, String nombre, double consumoElectrico, String fabricante,
                                 double temperatura, double presion) {
        super(id, nombre, consumoElectrico, fabricante);
        this.temperatura = temperatura;
        this.presion = presion;
    }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getPresion() { return presion; }
    public void setPresion(double presion) { this.presion = presion; }

    @Override
    public double medir() { return temperatura; }

    @Override
    public void registrarDatos() { }

    // toString detallado  
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%.1f°C)", getId(), getNombre(), getFabricante(), temperatura);
    }
}
