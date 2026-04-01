package edu.transport;

public class Motor extends Kendaraan {

    public Motor(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif = 90% (0.9) dari kecepatan maksimal
        double kecepatanEfektif = 0.9 * kecepatanMaks;
        return jarak / kecepatanEfektif;
    }
}