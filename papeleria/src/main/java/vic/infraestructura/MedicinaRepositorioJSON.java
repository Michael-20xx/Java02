package vic.infraestructura;

import vic.dominio.Medicina;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

import vic.infraestructura.MedicinaRepositorio;

public class MedicinaRepositorioJSON implements MedicinaRepositorio {
    // Atributos
    private String nombreArchivo;
    // Constructor
    public MedicinaRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }
    // Métodos
    @Override
    public List<Medicina> getAll(){
        try{
            String json = Files.readString(Path.of(nombreArchivo));
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Medicina>>(){}.getType();
            return gson.fromJson(json, tipoLista);
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: " + e.getMessage());
        }
    }
}
