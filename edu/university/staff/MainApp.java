package edu.university.staff;

public class MainApp {
    public static void main(String[] args) {
        // Membuat array bertipe Pegawai (Polymorphism)
        Pegawai[] daftarStaff = new Pegawai[3];

        // Mengisi array dengan objek Dosen dan StafAdministrasi
        daftarStaff[0] = new Dosen("Prof.Amer", 5000000, 10);
        daftarStaff[1] = new StafAdministrasi("Prof.Andri", 3000000, 5);
        daftarStaff[2] = new Dosen("Prof.Ade", 6000000, 12);

        // Menampilkan semua data
        System.out.println("=== DAFTAR GAJI PEGAWAI ===");
        for (Pegawai p : daftarStaff) {
            System.out.println("Nama      : " + p.nama);
            System.out.println("Gaji Total: Rp" + p.hitungGaji());
            System.out.println("---------------------------");
        }
    }
}