package edu.transport;

public abstract class Kendaraan {
    protected String nama;
    protected double kecepatanMaks;

    public Kendaraan(String nama, double kecepatanMaks) {
        this.nama = nama;
        this.kecepatanMaks = kecepatanMaks;
    }

    // Abstract method: tidak punya body/isi, wajib di-override anak
    public abstract double hitungWaktuTempuh(double jarak);
}