package vic.aplicacion;

import vic.presentacion.MedicinaConsola;
import vic.presentacion.MedicinaHTML;
import vic.presentacion.MedicinaSalida;
import vic.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {
    public static MedicinaSalida get(String tipo) {
        switch (tipo) {
            case "Consola" -> { return new MedicinaConsola(); }
            case "HTML" -> { return new MedicinaHTML(); }
            case "Ventana" -> { return new MedicinaVentana("Lista de Productos", 800, 600); }
            default -> { throw new RuntimeException("El tipo de salida no está disponible"); }
        }
    }
}