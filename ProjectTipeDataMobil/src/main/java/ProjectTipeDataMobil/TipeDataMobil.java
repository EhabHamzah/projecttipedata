package ProjectTipeDataobil;

import Kendaraan.Mobil;

public class TipeDataMobil {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM TIPEDATA MOBIL ===");
        System.out.println("===============================");
        
        // OBJECT 1: Menggunakan CONSTRUCTOR KOSONG (Default)
        Mobil mobil1 = new Mobil();
        System.out.println("MOBIL 1 (Constructor Kosong):");
        mobil1.tampilInfo();
        
        // Method dengan nilai balik
        double pajak1 = mobil1.hitungPajak();
        System.out.println("Pajak Mobil 1: Rp " + String.format("%,.0f", pajak1));
        
        // Method dengan parameter
        mobil1.beriDiskon(10); // Diskon 10%
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // OBJECT 2: Menggunakan CONSTRUCTOR PARAMETER
        Mobil mobil2 = new Mobil("Honda", "Civic Turbo", 2023, 550000000);
        System.out.println("MOBIL 2 (Constructor Parameter):");
        mobil2.tampilInfo();
        
        // Method dengan nilai balik
        double pajak2 = mobil2.hitungPajak();
        System.out.println("Pajak Mobil 2: Rp " + String.format("%,.0f", pajak2));
        
        // Method dengan parameter
        mobil2.beriDiskon(15); // Diskon 15%
    }
}