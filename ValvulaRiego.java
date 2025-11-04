// Válvula de riego que puede abrirse o cerrarse.
public class ValvulaRiego extends Dispositivo implements IAccionable {
    private boolean estadoAbierta;

    public ValvulaRiego(String id, String nombre, double consumoElectrico, String fabricante, boolean estadoAbierta) {
        super(id, nombre, consumoElectrico, fabricante);
        this.estadoAbierta = estadoAbierta;
    }

    public boolean isEstadoAbierta() { return estadoAbierta; }
    public void setEstadoAbierta(boolean estadoAbierta) { this.estadoAbierta = estadoAbierta; }

    @Override
    public void ejecutarAccion() { estadoAbierta = !estadoAbierta; }

    // toString con ID
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s)", getId(), getNombre(), getFabricante(),
                estadoAbierta ? "abierta" : "cerrada");
    }
}
