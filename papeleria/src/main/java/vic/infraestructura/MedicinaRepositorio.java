package vic.infraestructura;

import java.util.List;
import vic.dominio.Medicina;

public interface MedicinaRepositorio {
    List<Medicina> getAll();
}