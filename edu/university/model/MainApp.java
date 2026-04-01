package edu.university.model;

public class MainApp {
    public static void main(String[] args) {
        // Membuat 3 objek Mahasiswa
        Mahasiswa m1 = new Mahasiswa("22001", "Andi", 3.6);
        Mahasiswa m2 = new Mahasiswa("22002", "Budi", 3.1);
        Mahasiswa m3 = new Mahasiswa("22003", "Cici", 2.2);

        // Simpan di Array
        Mahasiswa[] list = {m1, m2, m3};

        // Tampilkan Data
        System.out.println("=== DATA MAHASISWA SOAL 1 ===");
        for (Mahasiswa m : list) {
            System.out.println("NIM: " + m.getNim() +
                    " | Nama: " + m.getNama() +
                    " | IPK: " + m.getIpk() +
                    " | Kategori: " + m.getKategoriIPK());
        }
    }
}