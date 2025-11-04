import java.util.List;

// Clase que formatea la información para mostrar en consola.
public class ConsolaView {

    public String obtenerMenuPrincipal() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== MENU - CATALOGO DE DISPOSITIVOS =====\n");
        sb.append("1) Listar todos los equipos\n");
        sb.append("2) Buscar equipo por ID\n");
        sb.append("3) Buscar equipo por Nombre\n");
        sb.append("4) Ordenar catálogo por consumo eléctrico\n");
        sb.append("5) Agregar dispositivo de ejemplo (Dron)\n");
        sb.append("0) Salir\n");
        sb.append("Seleccione una opción: ");
        return sb.toString();
    }

    public String formatearEquipo(Dispositivo d) {
        if (d == null) return "Equipo no encontrado.";
        return d.toString();
    }

    public String formatearLista(List<Dispositivo> lista) {
        if (lista == null || lista.isEmpty()) return "No hay dispositivos en el catálogo.";
        StringBuilder sb = new StringBuilder();
        sb.append("----- Lista de Dispositivos -----\n");
        for (Dispositivo d : lista) {
            sb.append(formatearEquipo(d)).append("\n");
        }
        sb.append("----- Fin de la lista -----");
        return sb.toString();
    }

    public String formatearMensaje(String m) {
        return m == null ? "" : m;
    }
}
