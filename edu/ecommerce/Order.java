package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    // INNER CLASS: OrderItem
    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }
    }

    // Method di class Order untuk menghitung total
    public double hitungTotal(OrderItem[] items) {
        total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    // Method untuk menampilkan rincian
    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("ID Pesanan : " + orderId);
        System.out.println("Pelanggan  : " + customerName);
        System.out.println("------------------------------------");
        System.out.printf("%-15s %-10s %-5s %-10s\n", "Produk", "Harga", "Qty", "Subtotal");

        for (OrderItem item : items) {
            System.out.printf("%-15s %-10.0f %-5d %-10.0f\n",
                    item.productName, item.price, item.quantity, item.getSubtotal());
        }

        System.out.println("------------------------------------");
        System.out.println("TOTAL BAYAR : Rp" + hitungTotal(items));
    }
}