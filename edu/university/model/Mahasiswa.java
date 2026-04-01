package edu.university.model;

public class Mahasiswa {
    // 1. Atribut dengan access modifier private (Encapsulation)
    private String nim;
    private String nama;
    private double ipk;

    // 2. Constructor tanpa parameter
    public Mahasiswa() {
    }

    // 2. Constructor dengan parameter lengkap
    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }

    // Getter dan Setter (Standar Encapsulation agar atribut bisa diakses/diubah)
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    // 3. Method getKategoriIPK()
    public String getKategoriIPK() {
        if (ipk >= 3.5) {
            return "Cumlaude";
        } else if (ipk >= 3.0) {
            return "Sangat Memuaskan";
        } else if (ipk >= 2.5) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }
}