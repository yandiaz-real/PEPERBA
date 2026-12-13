/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class StatusBarangRenderer extends DefaultTableCellRenderer {

    private final int kolomStok;
    private final int kolomKedaluwarsa;

    public StatusBarangRenderer(int kolomStok, int kolomKedaluwarsa) {
        this.kolomStok = kolomStok;
        this.kolomKedaluwarsa = kolomKedaluwarsa;
    }

    public static void terapkan(JTable tabel, int kolomStok, int kolomKedaluwarsa) {
        StatusBarangRenderer renderer = new StatusBarangRenderer(kolomStok, kolomKedaluwarsa);
        for (int i = 0; i < tabel.getColumnCount(); i++) {
            tabel.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    public static JPanel buatKeteranganWarna() {
        JPanel pnlLegenda = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 2));
        pnlLegenda.setOpaque(false);

        pnlLegenda.add(buatItemLegenda(
            new Color(250, 219, 216),
            new Color(146, 43, 33),
            "Merah: Sudah Kedaluwarsa / Stok Habis (0)"
        ));
        pnlLegenda.add(buatItemLegenda(
            new Color(252, 243, 207),
            new Color(147, 81, 22),
            "Kuning: Kedaluwarsa <= 30 Hari / Stok Menipis (<= 5)"
        ));

        return pnlLegenda;
    }

    private static JPanel buatItemLegenda(Color latar, Color teks, String keterangan) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        item.setOpaque(false);

        JLabel kotak = new JLabel("   ");
        kotak.setOpaque(true);
        kotak.setBackground(latar);
        kotak.setBorder(BorderFactory.createLineBorder(teks));

        JLabel lbl = new JLabel(keterangan);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(new Color(73, 80, 87));

        item.add(kotak);
        item.add(lbl);
        return item;
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        String teksTampil = value != null ? value.toString() : "";
        int levelPeringatan = 0;

        if (kolomStok >= 0 && kolomStok < table.getColumnCount()) {
            Object valStok = table.getValueAt(row, kolomStok);
            if (valStok != null) {
                try {
                    int stok = Integer.parseInt(valStok.toString().replaceAll("[^0-9-]", ""));
                    if (stok <= 0) {
                        levelPeringatan = Math.max(levelPeringatan, 2);
                    } else if (stok <= 5) {
                        levelPeringatan = Math.max(levelPeringatan, 1);
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        if (kolomKedaluwarsa >= 0 && kolomKedaluwarsa < table.getColumnCount()) {
            Object valExp = table.getValueAt(row, kolomKedaluwarsa);
            if (valExp != null) {
                String strExp = valExp.toString().trim();
                if (!strExp.isEmpty() && !strExp.equals("-")) {
                    try {
                        String bagianTanggal = strExp.length() >= 10 ? strExp.substring(0, 10) : strExp;
                        LocalDate tglExp = LocalDate.parse(bagianTanggal);
                        LocalDate hariIni = LocalDate.now();
                        long sisaHari = ChronoUnit.DAYS.between(hariIni, tglExp);

                        if (sisaHari <= 0) {
                            levelPeringatan = Math.max(levelPeringatan, 2);
                            if (column == kolomKedaluwarsa) {
                                teksTampil = bagianTanggal + " (KEDALUWARSA)";
                            }
                        } else if (sisaHari <= 30) {
                            levelPeringatan = Math.max(levelPeringatan, 1);
                            if (column == kolomKedaluwarsa) {
                                teksTampil = bagianTanggal + " (" + sisaHari + " hari lagi)";
                            }
                        }
                    } catch (Exception ignored) {
                    }
                }
            }
        }

        setText(teksTampil);
        setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        if (column == kolomStok || column == kolomKedaluwarsa) {
            setHorizontalAlignment(SwingConstants.CENTER);
        } else if (teksTampil.startsWith("Rp ")) {
            setHorizontalAlignment(SwingConstants.RIGHT);
        } else {
            setHorizontalAlignment(SwingConstants.LEFT);
        }

        if (!isSelected) {
            if (levelPeringatan == 2) {
                setBackground(new Color(250, 219, 216));
                setForeground(new Color(146, 43, 33));
                setFont(getFont().deriveFont(Font.BOLD));
            } else if (levelPeringatan == 1) {
                setBackground(new Color(252, 243, 207));
                setForeground(new Color(147, 81, 22));
                setFont(getFont().deriveFont(Font.BOLD));
            } else {
                setBackground(Color.WHITE);
                setForeground(new Color(33, 37, 41));
                setFont(getFont().deriveFont(Font.PLAIN));
            }
        }

        return this;
    }
}