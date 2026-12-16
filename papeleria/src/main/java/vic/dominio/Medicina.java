package vic.dominio;

public class Medicina {
    private String codigo;
    private String nombre;
    private String laboratorio;

    public Medicina() {
    }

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