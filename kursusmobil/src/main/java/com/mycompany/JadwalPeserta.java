/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kursusmobil;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Halaman untuk PESERTA: hanya melihat jadwal dan info paket (read-only).
 * Tidak ada tombol simpan / hapus / cetak seperti pada halaman admin.
 */
public class JadwalPeserta extends JFrame {

    private final String username;

    private final JCheckBox cbSaya = new JCheckBox("Hanya jadwal saya");
    private final JComboBox<String> cbPaket = new JComboBox<>(new String[]{"Manual", "Matic", "VIP"});
    private final JLabel lbInfoPaket = new JLabel(" ");
    private final JLabel lbJumlah = new JLabel(" ");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Tanggal", "Hari", "Jam", "Peserta", "Instruktur", "Mobil"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public JadwalPeserta(String username) {
        this.username = username;

        setTitle("Peserta - Jadwal Kursus Mobil");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        add(buatHeader(), BorderLayout.NORTH);

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBackground(Color.WHITE);
        isi.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        isi.add(buatInfoPaket(), BorderLayout.NORTH);
        isi.add(buatTabel(), BorderLayout.CENTER);
        add(isi, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bawah.setBackground(Color.WHITE);
        bawah.setBorder(BorderFactory.createEmptyBorder(0, 12, 4, 12));
        bawah.add(lbJumlah);
        add(bawah, BorderLayout.SOUTH);

        SwingUtilities.invokeLater(this::muat);
    }

    // ---------- tampilan ----------

    private JButton tombol(String teks) {
        JButton b = new JButton(teks);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBackground(Color.WHITE);
        b.setForeground(Color.BLACK);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                BorderFactory.createEmptyBorder(5, 16, 5, 16)));
        return b;
    }

    private JPanel buatHeader() {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(Color.BLACK);
        h.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel judul = new JLabel("JADWAL KURSUS MOBIL");
        judul.setForeground(Color.WHITE);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 18f));
        h.add(judul, BorderLayout.WEST);

        JLabel sapa = new JLabel("Halo, " + username);
        sapa.setForeground(Color.WHITE);
        h.add(sapa, BorderLayout.EAST);
        return h;
    }

    private JPanel buatInfoPaket() {
        JPanel kotak = new JPanel(new BorderLayout(0, 10));
        kotak.setBackground(Color.WHITE);
        kotak.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK), "Informasi Paket Kursus"));

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        atas.setBackground(Color.WHITE);
        JLabel l = new JLabel("Pilih paket");
        l.setFont(l.getFont().deriveFont(Font.BOLD));
        atas.add(l);
        atas.add(cbPaket);
        kotak.add(atas, BorderLayout.NORTH);

        lbInfoPaket.setOpaque(true);
        lbInfoPaket.setBackground(new Color(245, 245, 245));
        lbInfoPaket.setVerticalAlignment(SwingConstants.TOP);
        lbInfoPaket.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setBackground(Color.WHITE);
        pembungkus.setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 10));
        pembungkus.add(lbInfoPaket, BorderLayout.CENTER);
        kotak.add(pembungkus, BorderLayout.CENTER);

        cbPaket.addActionListener(e -> perbaruiInfoPaket());
        perbaruiInfoPaket();
        return kotak;
    }

    private JPanel buatTabel() {
        tabel.setRowHeight(26);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setGridColor(Color.BLACK);
        tabel.setBackground(Color.WHITE);
        tabel.setSelectionBackground(Color.BLACK);
        tabel.setSelectionForeground(Color.WHITE);
        tabel.getTableHeader().setBackground(Color.WHITE);
        tabel.getTableHeader().setForeground(Color.BLACK);
        tabel.getTableHeader().setFont(tabel.getTableHeader().getFont().deriveFont(Font.BOLD));
        JScrollPane sp = new JScrollPane(tabel);
        sp.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        sp.getViewport().setBackground(Color.WHITE);

        // Baris tombol: filter + refresh (kiri), logout (kanan)
        cbSaya.setBackground(Color.WHITE);
        cbSaya.addActionListener(e -> muat());
        JButton btnRefresh = tombol("Refresh");
        JButton btnLogout = tombol("Logout");
        btnRefresh.addActionListener(e -> muat());
        btnLogout.addActionListener(e -> logout());

        JPanel kiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        kiri.setBackground(Color.WHITE);
        kiri.add(cbSaya);
        kiri.add(btnRefresh);
        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        kanan.setBackground(Color.WHITE);
        kanan.add(btnLogout);
        JPanel baris = new JPanel(new BorderLayout());
        baris.setBackground(Color.WHITE);
        baris.add(kiri, BorderLayout.WEST);
        baris.add(kanan, BorderLayout.EAST);

        JPanel hasil = new JPanel(new BorderLayout(0, 8));
        hasil.setBackground(Color.WHITE);
        hasil.add(baris, BorderLayout.NORTH);
        hasil.add(sp, BorderLayout.CENTER);
        return hasil;
    }

    // ---------- data & aksi ----------

    private PaketKursus getPaketTerpilih() {
        String p = (String) cbPaket.getSelectedItem();
        if ("Matic".equals(p)) {
            return new PaketMatic();
        } else if ("VIP".equals(p)) {
            return new PaketVIP();
        }
        return new PaketManual();
    }

    private void perbaruiInfoPaket() {
        lbInfoPaket.setText(getPaketTerpilih().getDetailHtml());
    }

    // Ambil jadwal dari database (read-only)
    private void muat() {
        model.setRowCount(0);
        boolean hanyaSaya = cbSaya.isSelected();
        String sql = "SELECT * FROM jadwal_kursus"
                + (hanyaSaya ? " WHERE LOWER(nama_peserta) = LOWER(?)" : "")
                + " ORDER BY tanggal, jam";
        try (Connection c = koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (hanyaSaya) {
                ps.setString(1, username);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("tanggal"),
                        rs.getString("hari"),
                        rs.getString("jam").substring(0, 5),
                        rs.getString("nama_peserta"),
                        rs.getString("nama_instruktur"),
                        rs.getString("jenis_mobil")});
                }
            }
            lbJumlah.setText("Total: " + model.getRowCount() + " jadwal");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void logout() {
        this.dispose();
        main.main(new String[0]); // kembali ke form login
    }
}
