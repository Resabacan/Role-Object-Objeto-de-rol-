package mx.com.cuh.tendak.rol;

import mx.com.cuh.tendak.entidad.DispositivoTendaK;

/** Responsabilidad opcional para interpretar órdenes manuales. */
public class RolConduccionManual implements RolTendaK {
    public static final String ID = "conduccion-manual";
    private final String orden;

    public RolConduccionManual(String orden) {
        this.orden = orden;
    }

    @Override
    public String obtenerIdentificador() {
        return ID;
    }

    @Override
    public String obtenerNombre() {
        return "Conducción manual";
    }

    @Override
    public void ejecutar(DispositivoTendaK dispositivo) {
        System.out.println("[" + dispositivo.obtenerNumeroSerie()
                + "] Orden manual procesada: " + orden + ".");
    }
}
