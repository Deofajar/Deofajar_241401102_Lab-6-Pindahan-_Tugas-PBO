package edu.smartdevice;

public class SmartWatch implements Rechargeable, Connectable {
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    public SmartWatch() {
        this.batteryLevel = 0; // Default awal
        this.connected = false;
        this.ssid = "";
    }

    // Implementasi Rechargeable
    @Override
    public void chargeBattery(int menit) {
        this.batteryLevel += menit; // 1 menit = 1%
        if (this.batteryLevel > 100) {
            this.batteryLevel = 100;
        }
        System.out.println("Mengisi daya selama " + menit + " menit...");
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Implementasi Connectable
    @Override
    public void connectWifi(String ssid) {
        this.ssid = ssid;
        if (ssid != null && !ssid.isEmpty()) {
            this.connected = true;
            System.out.println("Menghubungkan ke WiFi: " + ssid);
        } else {
            this.connected = false;
        }
    }

    @Override
    public boolean isConnected() {
        return connected;
    }
}