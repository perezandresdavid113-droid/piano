package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private DefaultTableModel modelo;
    private JTable tabla;
    private JComboBox<Nota> cbNota;
    private JComboBox<Figura> cbFigura;
    private JTextField txtOctava;
    private ListaLigada melodia;

    public VentanaPrincipal() {
        setTitle("Reproductor de Música - Lista Ligada");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Carga inicial desde el JSON
        melodia = GestorJSON.cargar("cumpleaños.json");

        JPanel panelTop = new JPanel();
        cbNota = new JComboBox<>(Nota.values());
        cbFigura = new JComboBox<>(Figura.values());
        txtOctava = new JTextField(5);
        JButton btnAgregar = new JButton("Agregar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnReproducir = new JButton("Reproducir Melodía");

        panelTop.add(new JLabel("Nota:"));
        panelTop.add(cbNota);
        panelTop.add(new JLabel("Figura:"));
        panelTop.add(cbFigura);
        panelTop.add(new JLabel("Octava:"));
        panelTop.add(txtOctava);
        panelTop.add(btnAgregar);
        panelTop.add(btnLimpiar);
        panelTop.add(btnReproducir);

        String[] columnas = {"Nota", "Figura", "Octava"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        actualizarTabla();

        btnLimpiar.addActionListener(e -> {
            txtOctava.setText("");
            cbNota.setSelectedIndex(0);
            cbFigura.setSelectedIndex(0);
        });

        btnAgregar.addActionListener(e -> {
            try {
                int octava = Integer.parseInt(txtOctava.getText());
                NotaMusical nueva = new NotaMusical((Nota)cbNota.getSelectedItem(), (Figura)cbFigura.getSelectedItem(), octava);
                melodia.agregar(nueva);
                actualizarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: La octava debe ser un número");
            }
        });

        btnReproducir.addActionListener(e -> {
            new Thread(() -> melodia.reproducir()).start();
        });

        add(panelTop, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        Nodo actual = melodia.getCabeza();
        while (actual != null) {
            NotaMusical n = actual.getDato();
            modelo.addRow(new Object[]{n.getNota(), n.getFigura(), n.getOctava()});
            actual = actual.getSiguiente();
        }
    }
}