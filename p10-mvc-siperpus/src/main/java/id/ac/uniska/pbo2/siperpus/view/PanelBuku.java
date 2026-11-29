package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

public class PanelBuku extends javax.swing.JPanel {

    private JPanel atasPanel;
    private JPanel tombolPanel;
    private JButton tambahButton;
    private JButton ubahButton;
    private JButton hapusButton;
    private JPanel cariPanel;
    private JTextField cariField;
    private JButton cariButton;
    private JScrollPane tabelScroll;
    private JTable bukuTable;
    private JLabel statusLabel;
    private JPanel rootPanel;

    private final BukuTableModel model = new BukuTableModel();

    public PanelBuku() {
        bukuTable.setModel(model);
        bukuTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2 && bukuTable.getSelectedRow() >= 0) {
                    ubahButton.doClick();
                }
            }
        });

        cariField.putClientProperty("JTextField.placeholderText", "Kode, judul, atau penulis");
        bukuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bukuTable.getColumnModel().getColumn(1).setPreferredWidth(260);
        bukuTable.getColumnModel().getColumn(2).setPreferredWidth(160);
        bukuTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
        perbaruiTombol();
    }

    public JButton getTambahButton() { return tambahButton; }
    public JButton getUbahButton() { return ubahButton; }
    public JButton getHapusButton() { return hapusButton; }
    public JButton getCariButton() { return cariButton; }
    public JTextField getCariField() { return cariField; }
    public String getKataKunci() { return cariField.getText().trim(); }

    public void tampilkanData(List<Buku> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " buku");
        perbaruiTombol();
    }

    public Buku getBukuTerpilih() {
        int baris = bukuTable.getSelectedRow();
        return baris < 0 ? null : model.get(bukuTable.convertRowIndexToModel(baris));
    }

    public Buku tampilkanDialog(String judul, Buku awal) {
        return new DialogBuku(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void perbaruiTombol() {
        boolean adaPilihan = bukuTable.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }
}