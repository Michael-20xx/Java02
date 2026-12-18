package vic.presentacion;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Medicina;

public class ProductoTabla {

    private JPanel panel;

    public ProductoTabla(List<Medicina> lista) {
        panel = new JPanel(new BorderLayout());

        String[] columnas = {"Código", "Nombre", "Laboratorio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        if (lista != null) {
            for (Medicina m : lista) {
                modelo.addRow(new Object[]{
                    m.getCodigo(),
                    m.getNombre(),
                    m.getLaboratorio()
                });
            }
        }

        JTable tabla = new JTable(modelo);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}
