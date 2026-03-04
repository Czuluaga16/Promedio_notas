package gui;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaLista extends JFrame implements ActionListener {

    private JTextArea textArea;
    private JButton   btnCerrar;
    private String    contenido;

    public VentanaLista(String contenido) {
        this.contenido = contenido;
        setTitle("Lista de Estudiantes");
        setSize(680, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JLabel lblTitulo = new JLabel("LISTA COMPLETA DE ESTUDIANTES");
        lblTitulo.setFont(new Font("Verdana", Font.BOLD, 16));
        lblTitulo.setBounds(150, 15, 400, 30);
        add(lblTitulo);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        textArea.setText(contenido);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(20, 55, 630, 360);
        add(scrollPane);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(270, 430, 130, 25);
        btnCerrar.addActionListener(this);
        add(btnCerrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            this.dispose();
        }
    }
}
