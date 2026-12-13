import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: se requiere el nombre del archivo y su tipo");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1].toUpperCase();

            if (tipoArchivo.equals("TXT")) {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

                int contador = 0;

                for (String linea : datos) {
                    contador++;

                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio);

                    System.out.println(" " + contador + " - " +
                            medicina.getCodigo() + ": " +
                            medicina.getNombre() + " " +
                            medicina.getLaboratorio());
                }
            } else if (tipoArchivo.equals("JSON")) {
                String contenido = Files.readString(Path.of(nombreArchivo));
                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

                int contador = 0;

                for (JsonElement fila : datos) {
                

                    JsonObject campos = fila.getAsJsonObject();

                    String codigo = campos.get("codigo").getAsString();
                    String nombre = campos.get("nombre").getAsString();
                    String marca = campos.get("marca").getAsString();
                    int cantidad = campos.get("cantidad").getAsInt();
                    double precio = campos.get("precio").getAsDouble();

                    Producto producto = new Producto(codigo, nombre, marca, cantidad, precio);
                    contador++;
                    System.out.println(" " + contador + " - " +
                            producto.getCodigo() + ": " +
                            producto.getNombre() + " " +
                            producto.getMarca() + " - " +
                            producto.getCantidad() + " - $" +
                            producto.getPrecio());
                }
            } else {
                System.out.println("Tipo de archivo no soportado: " + tipoArchivo);
            }
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}

class Medicina {
    private String codigo;
    private String nombre;
    private String laboratorio;

    public Medicina(String codigo, String nombre, String laboratorio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }
}

class Producto {
    private String codigo;
    private String nombre;
    private String marca;
    private int cantidad;
    private double precio;

    public Producto(String codigo, String nombre, String marca, int cantidad, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getMarca() {
        return this.marca;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public double getPrecio() {
        return this.precio;
    }
}