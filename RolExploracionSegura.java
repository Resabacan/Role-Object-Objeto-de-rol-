package mx.com.cuh.tendak.rol;

import mx.com.cuh.tendak.entidad.DispositivoTendaK;

/** Responsabilidad opcional para explorar usando una distancia simulada. */
public class RolExploracionSegura implements RolTendaK {
    public static final String ID = "exploracion-segura";
    private final double distanciaCentimetros;
    private final double distanciaMinima;

    public RolExploracionSegura(double distanciaCentimetros, double distanciaMinima) {
        if (distanciaCentimetros < 0 || distanciaMinima < 0) {
            throw new IllegalArgumentException("Las distancias no pueden ser negativas.");
        }
        this.distanciaCentimetros = distanciaCentimetros;
        this.distanciaMinima = distanciaMinima;
    }

    @Override
    public String obtenerIdentificador() {
        return ID;
    }

    @Override
    public String obtenerNombre() {
        return "Exploración segura";
    }

    @Override
    public void ejecutar(DispositivoTendaK dispositivo) {
        System.out.println("[" + dispositivo.obtenerNumeroSerie()
                + "] Distancia simulada: " + distanciaCentimetros + " cm.");
        if (distanciaCentimetros <= distanciaMinima) {
            System.out.println("Obstáculo cercano: detener el avance.");
        } else {
            System.out.println("Camino despejado: se permite continuar.");
        }
    }
}
