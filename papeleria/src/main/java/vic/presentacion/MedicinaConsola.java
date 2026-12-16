package vic.presentacion;

import java.util.List;
import vic.dominio.Medicina;

public class MedicinaConsola implements MedicinaSalida {
    @Override
    public void show(List<Medicina> lista){
        int contador = 0;
        for (Medicina medicina: lista){
            contador++;
            System.out.println(" " + contador + ": "+
                medicina.getCodigo() + ": " +
                medicina.getNombre() + " " +
                medicina.getLaboratorio() ) ;
        }
    }
}
