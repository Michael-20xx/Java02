package vic;

import java.util.List;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.dominio.Configuracion;
import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.presentacion.MedicinaHTML;

public class App {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get();

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
            config.getTipoArchivo(),
            config.getNombreArchivo()
        );
        List<Medicina> lista = repo.getAll();

        MedicinaHTML html = new MedicinaHTML();
        html.show(lista, config.getNombrePlantillaHTML(), config.getNombreArchivoHTML());
    }
}