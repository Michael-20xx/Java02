package vic.presentacion;

import vic.dominio.Medicina;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.*;

public class ProductoVentana implements MedicinaSalida {

    // Atributos
    private String titulo;
    private int largo;
    private int alto;

    // Constructor
    public ProductoVentana(String titulo, int largo, int alto) {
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

        // Configurar la ventana
        ventana.setSize(Math.max(largo, 750), Math.max(alto, 450));
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(8, 8));

        // Agregar el formulario en el lado izquierdo
        ProductoFormulario formulario = new ProductoFormulario();
        JPanel panelFormulario = formulario.getPanel();
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Formulario"));
        panelFormulario.setPreferredSize(new Dimension(280, 0));
        ventana.add(panelFormulario, BorderLayout.WEST);

        // Agregar la tabla en el centro
        ProductoTabla tabla = new ProductoTabla(lista);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        ventana.revalidate();
        ventana.repaint();
        ventana.setVisible(true);
    }
}
