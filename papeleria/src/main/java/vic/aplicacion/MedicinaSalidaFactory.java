package vic.aplicacion;

import vic.presentacion.MedicinaConsola;
import vic.presentacion.MedicinaHTML;
import vic.presentacion.MedicinaSalida;

public class MedicinaSalidaFactory {
    public static MedicinaSalida get(String tipo) {
        switch (tipo) {
            case "Consola" -> { return new MedicinaConsola(); }
            case "HTML" -> { return new MedicinaHTML(); }
            default -> { throw new RuntimeException("El tipo de salida no está disponible"); }
        }
    }
}