import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        ControladorCatalogo controlador = new ControladorCatalogo();
        ConsolaView view = new ConsolaView();
        controlador.inicializarCatalogo();

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print(view.obtenerMenuPrincipal());
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.println(view.formatearLista(controlador.listarEquipos()));
                    break;
                case "2":
                    System.out.print("Ingrese ID del equipo: ");
                    System.out.println(view.formatearEquipo(controlador.buscarPorId(sc.nextLine().trim())));
                    break;
                case "3":
                    System.out.print("Ingrese nombre (o parte del nombre) del equipo: ");
                    System.out.println(view.formatearEquipo(controlador.buscarPorNombre(sc.nextLine().trim())));
                    break;
                case "4":
                    System.out.println(view.formatearLista(controlador.ordenarPorConsumo()));
                    break;
                case "5":
                    Dron nuevo = new Dron("D-RON-NEW", "Dron Nuevo", 1.05, "DroneCorp", 45.0, 100);
                    boolean agregado = controlador.agregarDispositivo(nuevo);
                    System.out.println(view.formatearMensaje(agregado ?
                            "Dron agregado correctamente." :
                            "No se pudo agregar: ID ya existe."));
                    break;
                case "0":
                    running = false;
                    System.out.println(view.formatearMensaje("Saliendo..."));
                    break;
                default:
                    System.out.println(view.formatearMensaje("Opción no válida. Intente de nuevo."));
            }

            if (running) {
                System.out.println();
                System.out.print("Presione ENTER para continuar...");
                sc.nextLine();
                System.out.println();
            }
        }

        sc.close();
    }
}
