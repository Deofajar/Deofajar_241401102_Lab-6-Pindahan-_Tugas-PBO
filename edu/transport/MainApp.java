package edu.transport;

public class MainApp {
    public static void main(String[] args) {
        double jarakTempuh = 120.0; // km

        // Membuat objek Mobil dan Motor
        Mobil mobil = new Mobil("Toyota Avanza", 100); // 100 km/jam
        Motor motor = new Motor("Honda Vario", 80);    // 80 km/jam

        // Menampilkan Hasil
        System.out.println("=== ESTIMASI WAKTU TEMPUH (120 KM) ===");

        System.out.println("Kendaraan : " + mobil.nama);
        System.out.printf("Waktu     : %.2f Jam\n", mobil.hitungWaktuTempuh(jarakTempuh));

        System.out.println("-------------------------------------");

        System.out.println("Kendaraan : " + motor.nama);
        System.out.printf("Waktu     : %.2f Jam\n", motor.hitungWaktuTempuh(jarakTempuh));
    }
}