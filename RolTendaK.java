package mx.com.cuh.tendak.rol;

import mx.com.cuh.tendak.entidad.DispositivoTendaK;

/** Contrato común para las responsabilidades opcionales del carrito. */
public interface RolTendaK {
    String obtenerIdentificador();
    String obtenerNombre();
    void ejecutar(DispositivoTendaK dispositivo);
}
