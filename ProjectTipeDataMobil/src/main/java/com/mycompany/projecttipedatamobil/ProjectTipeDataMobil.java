/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projecttipedatamobil;

import Kendaraan.Mobil;

/**
 * Project TipeData Mobil - 2 Constructor + Method
 * @author Ehab Hamzah (2410010450)
 */
public class ProjectTipeDataMobil {

    public static void main(String[] args) {
        System.out.println("=== PROGRAM TIPEDATA MOBIL ===");
        System.out.println("===============================");
        
        // OBJECT 1: Constructor KOSONG (Default)
        Mobil mobil1 = new Mobil();
        System.out.println("MOBIL 1 (Constructor Kosong):");
        mobil1.tampilInfo();
        
        // Method dengan NILAI BALIK
        double pajak1 = mobil1.hitungPajak();
        System.out.println("Pajak Mobil 1: Rp " + String.format("%,.0f", pajak1));
        
        // Method dengan PARAMETER
        mobil1.beriDiskon(10);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // OBJECT 2: Constructor PARAMETER
        Mobil mobil2 = new Mobil("Honda", "Civic Turbo", 2023, 550000000);
        System.out.println("MOBIL 2 (Constructor Parameter):");
        mobil2.tampilInfo();
        
        // Method dengan NILAI BALIK
        double pajak2 = mobil2.hitungPajak();
        System.out.println("Pajak Mobil 2: Rp " + String.format("%,.0f", pajak2));
        
        // Method dengan PARAMETER
        mobil2.beriDiskon(15);
    }
}