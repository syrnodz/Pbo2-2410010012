package id.ac.uniska.pbo2.siperpus.view;

import javax.swing.JPanel;

public class JendelaBuku extends javax.swing.JFrame {

    private JPanel rootPanel;
    private PanelBuku bukuPanel;

    public JendelaBuku(String judul) {
        setContentPane(rootPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle(judul);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    public PanelBuku getBukuPanel() {
        return bukuPanel;
    }
}