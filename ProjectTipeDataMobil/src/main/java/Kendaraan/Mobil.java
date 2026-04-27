package Kendaraan;

public class Mobil {
    // Atribut
    private String merk;
    private String model;
    private int tahun;
    private double harga;
    
    // CONSTRUCTOR 1: Kosong (Default)
    public Mobil() {
        this.merk = "Toyota";
        this.model = "Avanza";
        this.tahun = 2020;
        this.harga = 250000000;
    }
    
    // CONSTRUCTOR 2: Parameter Lengkap
    public Mobil(String merk, String model, int tahun, double harga) {
        this.merk = merk;
        this.model = model;
        this.tahun = tahun;
        this.harga = harga;
    }
    
    // METHOD TANPA NILAI BALIK (Void) - Tampil Info
    public void tampilInfo() {
        System.out.println("=== INFO MOBIL ===");
        System.out.println("Merk     : " + merk);
        System.out.println("Model    : " + model);
        System.out.println("Tahun    : " + tahun);
        System.out.println("Harga    : Rp " + String.format("%,.0f", harga));
        System.out.println();
    }
    
    // METHOD DENGAN NILAI BALIK (Return) - Hitung Pajak
    public double hitungPajak() {
        double pajak = harga * 0.12; // Pajak 12%
        return pajak;
    }
    
    // METHOD DENGAN PARAMETER - Ubah Harga Diskon
    public void beriDiskon(double persenDiskon) {
        double diskon = harga * (persenDiskon / 100);
        harga = harga - diskon;
        System.out.println("Diskon " + persenDiskon + "% diberikan!");
        System.out.println("Harga baru: Rp " + String.format("%,.0f", harga));
        System.out.println();
    }
    
    // Getter untuk cek harga setelah diskon
    public double getHarga() {
        return harga;
    }
}