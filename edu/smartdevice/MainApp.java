package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {
        // 1. Membuat objek SmartWatch
        SmartWatch myWatch = new SmartWatch();

        // 2. Mengisi baterai
        myWatch.chargeBattery(45); // Cas 45 menit

        // 3. Mencoba koneksi wifi
        myWatch.connectWifi("Rumah_Deo_WiFi");

        // 4. Menampilkan status baterai dan koneksi
        System.out.println("\n--- STATUS SMARTWATCH ---");
        System.out.println("Baterai     : " + myWatch.getBatteryLevel() + "%");
        System.out.println("Status WiFi : " + (myWatch.isConnected() ? "Terhubung ke " + "WiFi" : "Terputus"));

        // Contoh tes jika SSID kosong
        System.out.println("\n--- TES DISCONNECT ---");
        myWatch.connectWifi("");
        System.out.println("Status WiFi : " + (myWatch.isConnected() ? "Terhubung" : "Terputus"));
    }
}