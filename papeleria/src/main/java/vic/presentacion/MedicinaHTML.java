package vic.presentacion;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import vic.dominio.Medicina;

public class MedicinaHTML implements MedicinaSalida {
    @Override
    public void show(List<Medicina> lista) {
        show(lista, "plantillaHTML.txt", "salida.html");
    }

    public void show(List<Medicina> lista, String nombrePlantillaHTML, String nombreArchivoHTML) {
        String tabla = "<table>";
        for (Medicina medicina : lista) {
            String codigo = medicina.getCodigo();
            String nombre = medicina.getNombre();
            String laboratorio = medicina.getLaboratorio();
            String fila = "<tr>";
            fila += "<td>" + codigo + "</td>";
            fila += "<td>" + nombre + "</td>";
            fila += "<td>" + laboratorio + "</td>";
            fila += "</tr>";
            tabla += fila;
        }
        tabla += "</table>";
        try {
            String plantilla = Files.readString(Path.of(nombrePlantillaHTML));
            plantilla = plantilla.replace("</ListaMedicina>", tabla);
            Files.writeString(Path.of(nombreArchivoHTML), plantilla);
        } catch (Exception e) {
            String mensaje = "Error al generar archivos de salida HTML";
            throw new RuntimeException(mensaje, e);
        }
    }
}
