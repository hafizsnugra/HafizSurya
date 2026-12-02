/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kursusmobil;

public class PaketKursus {
    protected String namaPaket;
    protected double biaya;
    protected int jumlahPertemuan;

    public PaketKursus(String namaPaket, double biaya, int jumlahPertemuan) {
        this.namaPaket = namaPaket;
        setBiaya(biaya); // Menggunakan setter agar tervalidasi
        this.jumlahPertemuan = jumlahPertemuan;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        if (biaya > 0) {
            this.biaya = biaya;
        }
    }

    public int getJumlahPertemuan() {
        return jumlahPertemuan;
    }

    public void setJumlahPertemuan(int jumlahPertemuan) {
        if (jumlahPertemuan > 0) {
            this.jumlahPertemuan = jumlahPertemuan;
        }
    }

    public String getBiayaFormatted() {
        return "Rp " + String.format("%,.0f", biaya);
    }
    
        // Detail paket sebagai HTML per baris (Jenis, Sesi, Biaya, Materi).
    // Memecah getDetailInfo() yang berformat "Judul: isi | Judul: isi | ..."
    public String getDetailHtml() {
        String[] bagian = getDetailInfo().split("\\s*\\|\\s*");
        StringBuilder html = new StringBuilder("<html><table cellpadding='2'>");
        for (String b : bagian) {
            int i = b.indexOf(':');
            String judul = i > 0 ? b.substring(0, i).trim() : b;
            String isi = i > 0 ? b.substring(i + 1).trim() : "";
            isi = isi.replace("&", "&amp;");
            if (judul.equals("Biaya")) {
                isi = "<b>" + isi + "</b>";
            }
            html.append("<tr><td valign='top'><b>").append(judul)
                .append("</b></td><td valign='top'>: ").append(isi).append("</td></tr>");
        }
        return html.append("</table></html>").toString();
    }

    // Method dasar untuk di-override oleh subclass (Polymorphism)
    public String getDetailInfo() {
        return "Paket: " + namaPaket + " (" + jumlahPertemuan + "x Pertemuan) - " + getBiayaFormatted();
    }
}

// Subclass 1: Paket Manual
class PaketManual extends PaketKursus {
    public PaketManual() {
        super("Paket Pemula (Manual)", 1000000, 8);
    }

    @Override
    public String getDetailInfo() {
        return "Jenis: Kursus Mobil Manual | Sesi: " + jumlahPertemuan + "x | Biaya: " + getBiayaFormatted()
                + " | Materi: Kontrol kopling, setengah kopling, & tanjakan";
    }
}

// Subclass 2: Paket Matic
class PaketMatic extends PaketKursus {
    public PaketMatic() {
        super("Paket Mahir (Matic)", 1250000, 8);
    }

    @Override
    public String getDetailInfo() {
        return "Jenis: Kursus Mobil Matic | Sesi: " + jumlahPertemuan + "x | Biaya: " + getBiayaFormatted()
                + " | Materi: Handling transmisi (P-R-N-D) & manuver parkir";
    }
}

class PaketVIP extends PaketKursus {
    public PaketVIP() {
        super("Paket Master VIP", 2500000, 14);
    }

    @Override
    public String getDetailInfo() {
        return "Jenis: Kursus VIP (All-In-One) | Sesi: " + jumlahPertemuan + "x | Biaya: " + getBiayaFormatted()
                + " | Materi: Manual + Matic + Simulasi SIM (Gratis Antar-Jemput)";
    }
}