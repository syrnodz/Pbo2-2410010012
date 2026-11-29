package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Color;
import java.awt.Window;
import java.time.Year;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class DialogBuku extends javax.swing.JDialog {

    private JPanel contentPane;
    private JPanel formPanel;
    private JPanel labelPanel;
    private JLabel kodeLabel;
    private JLabel judulLabel;
    private JLabel penulisLabel;
    private JLabel tahunLabel;
    private JLabel stokLabel;
    private JPanel isianPanel;
    private JTextField kodeField;
    private JTextField judulField;
    private JTextField penulisField;
    private JTextField tahunField;
    private JSpinner stokSpinner;
    private JPanel bawahPanel;
    private JLabel pesanLabel;
    private JPanel tombolPanel;
    private JButton batalButton;
    private JButton simpanButton;

    private final int id;
    private Buku hasil;

    public DialogBuku(Window pemilik, String judul, Buku awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        setContentPane(contentPane);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        stokSpinner.setModel(new SpinnerNumberModel(1, 0, 999, 1));
        batalButton.addActionListener(e -> dispose());
        simpanButton.addActionListener(e -> simpan());

        id = awal == null ? 0 : awal.id();
        if (awal != null) {
            kodeField.setText(awal.kode());
            judulField.setText(awal.judul());
            penulisField.setText(awal.penulis());
            tahunField.setText(String.valueOf(awal.tahun()));
            stokSpinner.setValue(awal.stok());
        }

        kodeField.putClientProperty("JTextField.placeholderText", "Contoh: PBO-001");
        tahunField.putClientProperty("JTextField.placeholderText", "Contoh: 2024");
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark() ? new Color(0xFF8A80) : new Color(0xC62828));

        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void simpan() {
        String kode = kodeField.getText().trim().toUpperCase();
        String judul = judulField.getText().trim();
        String penulis = penulisField.getText().trim();

        if (!kode.matches("[A-Z]{2,4}-\\d{3}")) {
            tandai(kodeField, "Kode berisi 2 sampai 4 huruf, tanda minus, dan 3 angka");
            return;
        }
        if (judul.isEmpty()) {
            tandai(judulField, "Judul wajib diisi");
            return;
        }
        if (penulis.isEmpty()) {
            tandai(penulisField, "Penulis wajib diisi");
            return;
        }
        int tahunIni = Year.now().getValue();
        int tahun = bacaAngka(tahunField.getText());
        if (tahun < 1900 || tahun > tahunIni) {
            tandai(tahunField, "Tahun terbit berupa angka 1900 sampai " + tahunIni);
            return;
        }

        hasil = new Buku(id, kode, judul, penulis, tahun, (Integer) stokSpinner.getValue());
        dispose();
    }

    private static int bacaAngka(String teks) {
        try { return Integer.parseInt(teks.trim()); } catch (NumberFormatException e) { return -1; }
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    public Buku tampilkan() {
        setVisible(true);
        return hasil;
    }
}