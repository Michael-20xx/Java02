package vic.presentacion;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Medicina;

public class MedicinaVentana implements MedicinaSalida {

    // Atributos
    private String titulo;
    private int largo;
    private int alto;

    // Constructor
    public MedicinaVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Configurar la tabla
        String[] columnas = {
            "Código", "Nombre", "Laboratorio"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : lista) {
            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio()
            };

            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        ventana.add(scroll);
        ventana.setVisible(true);
    }
}
