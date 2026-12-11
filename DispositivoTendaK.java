package mx.com.cuh.tendak.entidad;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import mx.com.cuh.tendak.rol.RolTendaK;

/** Mantiene la identidad del carrito y administra sus roles activos. */
public class DispositivoTendaK {
    private final String numeroSerie;
    private final Map<String, RolTendaK> rolesActivos;

    public DispositivoTendaK(String numeroSerie) {
        if (numeroSerie == null || numeroSerie.isBlank()) {
            throw new IllegalArgumentException("El número de serie es obligatorio.");
        }
        this.numeroSerie = numeroSerie;
        this.rolesActivos = new LinkedHashMap<>();
    }

    public String obtenerNumeroSerie() {
        return numeroSerie;
    }

    public void agregarRol(RolTendaK rol) {
        if (rol == null) {
            throw new IllegalArgumentException("No se puede agregar un rol nulo.");
        }
        rolesActivos.put(rol.obtenerIdentificador(), rol);
        System.out.println("Rol agregado: " + rol.obtenerNombre());
    }

    public RolTendaK obtenerRol(String identificador) {
        return rolesActivos.get(identificador);
    }

    public boolean tieneRol(String identificador) {
        return rolesActivos.containsKey(identificador);
    }

    public boolean quitarRol(String identificador) {
        RolTendaK retirado = rolesActivos.remove(identificador);
        if (retirado != null) {
            System.out.println("Rol retirado: " + retirado.obtenerNombre());
            return true;
        }
        return false;
    }

    public Collection<RolTendaK> obtenerRolesActivos() {
        return java.util.Collections.unmodifiableCollection(rolesActivos.values());
    }

    public void ejecutarRol(String identificador) {
        RolTendaK rol = obtenerRol(identificador);
        if (rol == null) {
            System.out.println("No se puede ejecutar: el rol '" + identificador + "' no está activo.");
            return;
        }
        rol.ejecutar(this);
    }
}
