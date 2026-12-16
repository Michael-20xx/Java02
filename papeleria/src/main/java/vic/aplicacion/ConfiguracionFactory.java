package vic.aplicacion;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import vic.dominio.Configuracion;

public class ConfiguracionFactory {

    public static Configuracion get() {
        try {
            String contenido = Files.readString(Path.of("config.json"));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            Configuracion config = null;

            for (JsonElement elemento : datos) {
                JsonObject campos = elemento.getAsJsonObject();
                config = new Configuracion(
                    campos.get("tipoArchivo").getAsString(),
                    campos.get("nombreArchivo").getAsString(),
                    campos.get("tipoSalida").getAsString(),
                    campos.get("nombreArchivoHTML").getAsString(),
                    campos.get("nombrePlantillaHTML").getAsString()
                );
            }

            if (config == null) {
                throw new RuntimeException("No hay configuración en el archivo JSON");
            }
            return config;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer configuración: " + e.getMessage(), e);
        }
    }
}