package mx.com.cuh.tendak.app;

import mx.com.cuh.tendak.entidad.DispositivoTendaK;
import mx.com.cuh.tendak.rol.RolConduccionManual;
import mx.com.cuh.tendak.rol.RolExploracionSegura;

public class Principal {
    public static void main(String[] args) {
        DispositivoTendaK carrito = new DispositivoTendaK("TENDAK-2WD-001");

        System.out.println("=== DEMOSTRACIÓN ROLE OBJECT: TENDAK ===");
        carrito.agregarRol(new RolConduccionManual("avanzar a velocidad moderada"));
        carrito.agregarRol(new RolExploracionSegura(18.0, 25.0));

        System.out.println("\nIdentidad estable: " + carrito.obtenerNumeroSerie());
        System.out.println("Cantidad de roles activos: " + carrito.obtenerRolesActivos().size());
        for (var rol : carrito.obtenerRolesActivos()) {
            System.out.println("- " + rol.obtenerNombre());
        }

        System.out.println("\n--- Ejecución de roles ---");
        carrito.ejecutarRol(RolConduccionManual.ID);
        carrito.ejecutarRol(RolExploracionSegura.ID);

        System.out.println("\n--- Retiro de un rol ---");
        carrito.quitarRol(RolConduccionManual.ID);
        System.out.println("¿Exploración sigue activa? "
                + carrito.tieneRol(RolExploracionSegura.ID));
        System.out.println("¿Conducción manual sigue activa? "
                + carrito.tieneRol(RolConduccionManual.ID));
        carrito.ejecutarRol(RolExploracionSegura.ID);
    }
}
