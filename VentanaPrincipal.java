import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private JTextField txtDocumento, txtNombre, txtMateria;
    private JTextField txtNota1, txtNota2, txtNota3;
    private JLabel lblPromedio;
    private JTextArea areaDatos;

    private JButton btnCalcular, btnLimpiar, btnConsultar, btnLista;

    private ControladorEstudiantes controlador = new ControladorEstudiantes();
    private Procesos procesos = new Procesos();

    public VentanaPrincipal() {

        setTitle("SISTEMA CONTROL DE NOTAS");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel titulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setBounds(150, 20, 400, 30);
        add(titulo);

        JLabel lblDoc = new JLabel("Documento:");
        lblDoc.setBounds(50, 80, 100, 25);
        add(lblDoc);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(140, 80, 200, 25);
        add(txtDocumento);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(370, 80, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(430, 80, 200, 25);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(50, 120, 100, 25);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(140, 120, 200, 25);
        add(txtMateria);

        JLabel lblN1 = new JLabel("Nota1:");
        lblN1.setBounds(50, 170, 100, 25);
        add(lblN1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(100, 170, 100, 25);
        add(txtNota1);

        JLabel lblN2 = new JLabel("Nota2:");
        lblN2.setBounds(250, 170, 100, 25);
        add(lblN2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(300, 170, 100, 25);
        add(txtNota2);

        JLabel lblN3 = new JLabel("Nota3:");
        lblN3.setBounds(450, 170, 100, 25);
        add(lblN3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(500, 170, 100, 25);
        add(txtNota3);

        lblPromedio = new JLabel("");
        lblPromedio.setBounds(50, 220, 600, 25);
        add(lblPromedio);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(80, 260, 120, 30);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(220, 260, 120, 30);
        add(btnLimpiar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(360, 260, 120, 30);
        add(btnConsultar);

        btnLista = new JButton("Lista");
        btnLista.setBounds(500, 260, 120, 30);
        add(btnLista);

        areaDatos = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaDatos);
        scroll.setBounds(50, 320, 580, 150);
        add(scroll);

        areaDatos.setBorder(BorderFactory.createTitledBorder("DATOS ESTUDIANTES"));

        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnLista.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            calcular();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnConsultar) {
            consultar();
        } else if (e.getSource() == btnLista) {
            listar();
        }
    }

    private void calcular() {

        try {

            String doc = txtDocumento.getText();
            String nombre = txtNombre.getText();
            String materia = txtMateria.getText();

            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());

            Estudiante est = new Estudiante(doc, nombre, materia, n1, n2, n3);

            String resultado = procesos.generarResultado(est);

            if (est.getPromedio() < 3.5) {
                lblPromedio.setForeground(Color.RED);
            } else {
                lblPromedio.setForeground(Color.BLUE);
            }

            lblPromedio.setText(resultado);

            controlador.agregar(est);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números válidos");
        }
    }

    private void consultar() {

        String doc = txtDocumento.getText();
        Estudiante est = controlador.buscar(doc);

        if (est != null) {

            txtNombre.setText(est.getNombre());
            txtMateria.setText(est.getMateria());
            txtNota1.setText(String.valueOf(est.getNota1()));
            txtNota2.setText(String.valueOf(est.getNota2()));
            txtNota3.setText(String.valueOf(est.getNota3()));

        } else {
            JOptionPane.showMessageDialog(this, "Estudiante no encontrado");
        }
    }

    private void listar() {

        areaDatos.setText("");

        for (Estudiante e : controlador.getLista()) {

            areaDatos.append(
                "Documento: " + e.getDocumento() +
                " | Nombre: " + e.getNombre() +
                " | Materia: " + e.getMateria() +
                " | Promedio: " + e.getPromedio() + "\n\n"
            );
        }
    }

    private void limpiar() {

        txtDocumento.setText("");
        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblPromedio.setText("");
    }
}
