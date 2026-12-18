package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class ProductoFormulario {

    // Atributos
    private JPanel panel;

    // Constructor
    public ProductoFormulario() {

        // Creación de etiquetas y campos
        JLabel lblCodigo = new JLabel("Código:");
        JTextField txtCodigo = new JTextField(12);

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField(12);

        JLabel lblLaboratorio = new JLabel("Laboratorio:");
        JTextField txtLaboratorio = new JTextField(12);

        // Creación de botones
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Panel de etiquetas y campos (3 filas, 2 columnas)
        JPanel campos = new JPanel(new GridLayout(3, 2));

        campos.add(lblCodigo);
        campos.add(txtCodigo);
        campos.add(lblNombre);
        campos.add(txtNombre);
        campos.add(lblLaboratorio);
        campos.add(txtLaboratorio);

        // Panel de botones
        JPanel botones = new JPanel();

        botones.add(btnGrabar);
        botones.add(btnBorrar);

        // Panel principal
        panel = new JPanel(new BorderLayout());

        panel.add(campos, BorderLayout.NORTH);
        panel.add(botones, BorderLayout.SOUTH);
    }

    // Métodos
    public JPanel getPanel() {
        return panel;
    }
}
