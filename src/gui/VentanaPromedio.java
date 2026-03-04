package gui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;

import entidades.Estudiante;
import clases.Procesos;
import clases.ModeloDatos;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtDocumento;
    private JTextField txtMateria;
    private JTextField txtNombre;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;

    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnConsultaIndividual;
    private JButton btnLista;
    private JButton btnEliminar;
    private JButton btnActualizar;

    private JLabel lblResultado;

    private JScrollPane scrollPane;
    private JTextArea   textArea;

    private Procesos    misProcesos;
    private ModeloDatos miModeloDatos;
    
    public VentanaPromedio() {
        misProcesos   = new Procesos();
        miModeloDatos = new ModeloDatos();
        setTitle("Promedio estudiantes");
        setSize(680, 620);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JLabel lblTitulo = new JLabel("SISTEMA CONTROL DE NOTAS");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 22));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(10, 15, 644, 50);
        add(lblTitulo);

        JLabel lblDocumento = new JLabel("Documento:");
        lblDocumento.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblDocumento.setBounds(24, 80, 80, 22);
        add(lblDocumento);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(106, 82, 150, 19);
        add(txtDocumento);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblNombre.setBounds(24, 117, 72, 22);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setColumns(10);
        txtNombre.setBounds(106, 119, 201, 19);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblMateria.setBounds(348, 117, 72, 22);
        add(lblMateria);

        txtMateria = new JTextField();
        txtMateria.setBounds(430, 119, 210, 19);
        add(txtMateria);

        JLabel lblNota1 = new JLabel("Nota1:");
        lblNota1.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblNota1.setBounds(24, 159, 72, 22);
        add(lblNota1);

        txtNota1 = new JTextField();
        txtNota1.setColumns(10);
        txtNota1.setBounds(106, 161, 96, 19);
        add(txtNota1);

        JLabel lblNota2 = new JLabel("Nota2:");
        lblNota2.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblNota2.setBounds(227, 159, 72, 22);
        add(lblNota2);

        txtNota2 = new JTextField();
        txtNota2.setColumns(10);
        txtNota2.setBounds(309, 161, 96, 19);
        add(txtNota2);

        JLabel lblNota3 = new JLabel("Nota3:");
        lblNota3.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblNota3.setBounds(431, 159, 72, 22);
        add(lblNota3);

        txtNota3 = new JTextField();
        txtNota3.setColumns(10);
        txtNota3.setBounds(513, 161, 127, 19);
        add(txtNota3);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblResultado.setBounds(24, 210, 620, 22);
        add(lblResultado);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(24, 250, 120, 25);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(155, 250, 120, 25);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnConsultaIndividual = new JButton("Consultar");
        btnConsultaIndividual.setBounds(286, 250, 120, 25);
        btnConsultaIndividual.addActionListener(this);
        add(btnConsultaIndividual);

        btnLista = new JButton("Lista");
        btnLista.setBounds(417, 250, 100, 25);
        btnLista.addActionListener(this);
        add(btnLista);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(530, 250, 100, 25);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(286, 285, 120, 25);
        btnActualizar.addActionListener(this);
        add(btnActualizar);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(20, 325, 630, 260);
        add(scrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if      (e.getSource() == btnCalcular)            calcular();
        else if (e.getSource() == btnLimpiar)             limpiar();
        else if (e.getSource() == btnConsultaIndividual)  consultaIndividual();
        else if (e.getSource() == btnLista)               abrirVentanaLista();
        else if (e.getSource() == btnEliminar)            eliminar();
        else if (e.getSource() == btnActualizar)          actualizar();
    }

    private void calcular() {
    	 try {
    	        
    	        if (txtDocumento.getText().trim().isEmpty() ||
    	            txtNombre.getText().trim().isEmpty()    ||
    	            txtMateria.getText().trim().isEmpty()   ||
    	            txtNota1.getText().trim().isEmpty()     ||
    	            txtNota2.getText().trim().isEmpty()     ||
    	            txtNota3.getText().trim().isEmpty()) {
    	            JOptionPane.showMessageDialog(null,
    	                "Por favor complete todos los campos.",
    	                "Error de validación", JOptionPane.ERROR_MESSAGE);
    	            return;
    	        }

    	        
    	        String doc = txtDocumento.getText().trim();
    	        if (!doc.matches("[0-9]+")) {
    	            JOptionPane.showMessageDialog(null,
    	                "Por favor ingrese solo números en el documento.",
    	                "Error de validación", JOptionPane.ERROR_MESSAGE);
    	            txtDocumento.requestFocus();
    	            return;
    	        }

    	        String nombre = txtNombre.getText().trim();
    	        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
    	            JOptionPane.showMessageDialog(null,
    	                "En el apartado de Nombre solo se permiten letras.",
    	                "Error de validación", JOptionPane.ERROR_MESSAGE);
    	            txtNombre.requestFocus();
    	            return;
    	        }
    	        String materia = txtMateria.getText().trim();
    	        if (!materia.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
    	        	JOptionPane.showMessageDialog(null,
    	        	"en el apartado de Materia solo se perminten letras.",
    	        	"Error de validación", JOptionPane.ERROR_MESSAGE);
    	        	txtMateria.requestFocus();
    	        	return;
    	        }
        	
            Estudiante miEstudiante = new Estudiante();
            miEstudiante.setDocumento(doc);
            miEstudiante.setNombre(nombre); 
            
            miEstudiante.setMateria(materia);
            miEstudiante.setNota1(Double.parseDouble(txtNota1.getText().trim()));
            miEstudiante.setNota2(Double.parseDouble(txtNota2.getText().trim()));
            miEstudiante.setNota3(Double.parseDouble(txtNota3.getText().trim()));

            double promedio = misProcesos.calcularPromedio(miEstudiante);
            miEstudiante.setPromedio(promedio);

            if (promedio != -1) {
            	if (promedio < 3.5) {
            	    lblResultado.setText("  " + miEstudiante.getNombre()
            	            + "  |  Materia: " + miEstudiante.getMateria()
            	            + "  |  Promedio: " + String.format("%.2f", promedio)
            	            + "  ✘ REPROBADO");
            	    lblResultado.setForeground(Color.RED);
            	    lblResultado.setFont(new Font("Tahoma", Font.BOLD, 13));
            	} else {
            	    lblResultado.setText("  " + miEstudiante.getNombre()
            	            + "  |  Materia: " + miEstudiante.getMateria()
            	            + "  |  Promedio: " + String.format("%.2f", promedio)
            	            + "  ✔ APROBADO");
            	    lblResultado.setForeground(new Color(0, 150, 0));
            	    lblResultado.setFont(new Font("Tahoma", Font.BOLD, 13));
            	}
            	String registro = miModeloDatos.registrarEstudiante(miEstudiante);
                if (!registro.equals("ok")) {
                    JOptionPane.showMessageDialog(null,
                            "⚠️  El estudiante con documento " + miEstudiante.getDocumento()
                            + " ya se encuentra registrado en el sistema.",
                            "Estudiante Duplicado", JOptionPane.WARNING_MESSAGE);
                }
                
                textArea.setText(miModeloDatos.imprimirListaEstudiantes());
                
            } else {
                lblResultado.setText("  ✘  Las notas deben estar entre 0 y 5. Por favor verifique los datos.");
                lblResultado.setForeground(Color.RED);
                lblResultado.setFont(new Font("Tahoma", Font.BOLD, 13));
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "⚠️  Solo se permiten números en los campos de Nota1, Nota2 y Nota3.",
                    "Error en las notas", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("Resultado:");
        lblResultado.setForeground(Color.BLACK);
        textArea.setText("");
    }

    private void consultaIndividual() {
        String documento = JOptionPane.showInputDialog(null,
                "Ingrese el documento del estudiante a consultar:");
        if (documento == null || documento.trim().isEmpty()) return;

        Estudiante encontrado = miModeloDatos.consultaEstudiante(documento.trim());
        if (encontrado != null) {
            txtDocumento.setText(encontrado.getDocumento());
            txtNombre.setText(encontrado.getNombre());
            txtMateria.setText(encontrado.getMateria());
            txtNota1.setText(encontrado.getNota1() + "");
            txtNota2.setText(encontrado.getNota2() + "");
            txtNota3.setText(encontrado.getNota3() + "");
            lblResultado.setText("El promedio es: " + String.format("%.2f", encontrado.getPromedio()));
            lblResultado.setForeground(encontrado.getPromedio() < 3.5 ? Color.RED : Color.BLUE);
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró el estudiante.",
                    "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void abrirVentanaLista() {
        String lista = miModeloDatos.imprimirListaEstudiantes();
        textArea.setText(lista); 
        VentanaLista vl = new VentanaLista(lista);
        vl.setVisible(true);
    }

    private void eliminar() {
        String documento = JOptionPane.showInputDialog(null,
                "Ingrese el documento del estudiante a eliminar:");
        if (documento == null || documento.trim().isEmpty()) return;

        String resultado = miModeloDatos.eliminarEstudiante(documento.trim());
        if (resultado.equals("ok")) {
            JOptionPane.showMessageDialog(null, "Estudiante eliminado correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiar();
        } else {
            JOptionPane.showMessageDialog(null, resultado,
                    "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizar() {
        try {
            Estudiante miEstudiante = new Estudiante();
            miEstudiante.setDocumento(txtDocumento.getText().trim());
            miEstudiante.setNombre(txtNombre.getText().trim());
            miEstudiante.setMateria(txtMateria.getText().trim());
            miEstudiante.setNota1(Double.parseDouble(txtNota1.getText().trim()));
            miEstudiante.setNota2(Double.parseDouble(txtNota2.getText().trim()));
            miEstudiante.setNota3(Double.parseDouble(txtNota3.getText().trim()));

            double promedio = misProcesos.calcularPromedio(miEstudiante);
            if (promedio == -1) {
                JOptionPane.showMessageDialog(null,
                        "Notas inválidas: deben estar entre 0 y 5.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            miEstudiante.setPromedio(promedio);

            String resultado = miModeloDatos.actualizarEstudiante(miEstudiante);
            if (resultado.equals("ok")) {
                JOptionPane.showMessageDialog(null, "Estudiante actualizado correctamente.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                lblResultado.setText("Actualizado — Promedio: " + String.format("%.2f", promedio));
                lblResultado.setForeground(promedio < 3.5 ? Color.RED : Color.BLUE);
            } else {
                JOptionPane.showMessageDialog(null, resultado,
                        "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "Por favor ingrese valores numéricos válidos en las notas.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}