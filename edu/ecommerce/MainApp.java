package edu.ecommerce;

public class MainApp {
    public static void main(String[] args) {
        // 1. Buat objek Order induk
        Order orderanDeo = new Order("ORD-001", "Deo");

        // 2. Buat minimal 3 OrderItem (Gunakan objek orderanDeo untuk membuat inner class)
        Order.OrderItem item1 = orderanDeo.new OrderItem("Laptop", 15000000, 1);
        Order.OrderItem item2 = orderanDeo.new OrderItem("Mouse", 250000, 2);
        Order.OrderItem item3 = orderanDeo.new OrderItem("Keyboard", 500000, 1);

        // Simpan dalam array
        Order.OrderItem[] daftarItem = {item1, item2, item3};

        // 3. Tampilkan rincian (otomatis menghitung total di dalamnya)
        System.out.println("=== RINCIAN PESANAN E-COMMERCE ===");
        orderanDeo.tampilkanRincian(daftarItem);
    }
}