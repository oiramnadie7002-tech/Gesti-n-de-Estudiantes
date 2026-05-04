/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemacontrolescolar;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import logica.SistemaDAO;

public class SistemaControlEscolar extends JFrame {
    private SistemaDAO dao = new SistemaDAO();
    private JTextField txtNom, txtMat, txtIdC, txtMateria, txtIdEst, txtIdMat, txtCal;
    private JTable tablaAlumnos, tablaNotas;

    public SistemaControlEscolar() {
        setTitle("Sistema Control Escolar ITSAL - v2.0 (Evita Duplicados)");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        // --- PANELES DE ENTRADA (ARRIBA) ---
        JPanel pnlNorte = new JPanel(new GridLayout(1, 3, 10, 10));
        
        // Alumnos
        JPanel pnlAlu = crearPanel("Alumnos", new Color(225, 235, 255));
        pnlAlu.add(new JLabel("Nombre:")); txtNom = new JTextField(); pnlAlu.add(txtNom);
        pnlAlu.add(new JLabel("Matrícula:")); txtMat = new JTextField(); pnlAlu.add(txtMat);
        pnlAlu.add(new JLabel("ID Carrera:")); txtIdC = new JTextField(); pnlAlu.add(txtIdC);
        JButton btnAlta = new JButton("Registrar");
        btnAlta.addActionListener(e -> { 
            dao.altaEstudiante(txtNom.getText(), txtMat.getText(), Integer.parseInt(txtIdC.getText())); 
            actualizarTablas(); 
        });
        JButton btnBaja = new JButton("Baja");
        btnBaja.addActionListener(e -> { 
            dao.eliminarEstudiante(txtMat.getText()); 
            actualizarTablas(); 
        });
        pnlAlu.add(btnAlta); pnlAlu.add(btnBaja);

        // Materias
        JPanel pnlMat = crearPanel("Materias", new Color(225, 255, 225));
        pnlMat.add(new JLabel("Materia:")); txtMateria = new JTextField(); pnlMat.add(txtMateria);
        JButton btnMat = new JButton("Guardar");
        btnMat.addActionListener(e -> { 
            dao.registrarMateria(txtMateria.getText()); 
            txtMateria.setText(""); 
            JOptionPane.showMessageDialog(this, "Materia guardada.");
        });
        pnlMat.add(btnMat);

        // Notas
        JPanel pnlCal = crearPanel("Notas", new Color(255, 245, 225));
        pnlCal.add(new JLabel("ID Est:")); txtIdEst = new JTextField(); pnlCal.add(txtIdEst);
        pnlCal.add(new JLabel("ID Mat:")); txtIdMat = new JTextField(); pnlCal.add(txtIdMat);
        pnlCal.add(new JLabel("Calif:")); txtCal = new JTextField(); pnlCal.add(txtCal);
        JButton btnCal = new JButton("Asignar/Actualizar");
        btnCal.addActionListener(e -> { 
            dao.asignarCalificacion(Integer.parseInt(txtIdEst.getText()), Integer.parseInt(txtIdMat.getText()), Double.parseDouble(txtCal.getText())); 
            actualizarTablas();
        });
        pnlCal.add(btnCal);

        pnlNorte.add(pnlAlu); pnlNorte.add(pnlMat); pnlNorte.add(pnlCal);
        add(pnlNorte, BorderLayout.NORTH);

        // --- PANELES DE VISTA (CENTRO) ---
        JPanel pnlCentro = new JPanel(new GridLayout(1, 2, 15, 15));
        
        tablaAlumnos = new JTable();
        tablaAlumnos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pnlCentro.add(new JScrollPane(tablaAlumnos));

        tablaNotas = new JTable();
        pnlCentro.add(new JScrollPane(tablaNotas));

        // Evento: Clic en alumno -> Ver sus notas
        tablaAlumnos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tablaAlumnos.getSelectedRow() != -1) {
                int id = (int) tablaAlumnos.getValueAt(tablaAlumnos.getSelectedRow(), 0);
                tablaNotas.setModel(dao.consultarCalificacionesPorAlumno(id));
            }
        });

        add(pnlCentro, BorderLayout.CENTER);
        actualizarTablas(); // Carga inicial
        setLocationRelativeTo(null);
    }

    private void actualizarTablas() {
        tablaAlumnos.setModel(dao.consultarAlumnosTabular());
        // Si hay un alumno seleccionado, refrescar también sus notas
        if (tablaAlumnos.getSelectedRow() != -1) {
            int id = (int) tablaAlumnos.getValueAt(tablaAlumnos.getSelectedRow(), 0);
            tablaNotas.setModel(dao.consultarCalificacionesPorAlumno(id));
        }
    }

    private JPanel crearPanel(String t, Color c) {
        JPanel p = new JPanel(new GridLayout(0, 2, 5, 5));
        p.setBorder(BorderFactory.createTitledBorder(t));
        p.setBackground(c);
        return p;
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new SistemaControlEscolar().setVisible(true));
    }
}


//MatusMedinaMarioEidan
//CastroVillalobosElvisDaniel
//RicardezPerezAssiriaAstrid
//PinzónGranellTonaliGilbeerto