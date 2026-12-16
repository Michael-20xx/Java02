package vic;

import java.util.ArrayList;
import java.util.List;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.aplicacion.MedicinaSalidaFactory;
import vic.dominio.Configuracion;
import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.presentacion.MedicinaSalida;

public class App {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get();
        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo());
        List<Medicina> lista = repo.getAll();

        MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());
        salida.show(lista);
    }
}