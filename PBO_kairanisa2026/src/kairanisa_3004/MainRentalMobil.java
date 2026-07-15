/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kairanisa_3004;

import java.util.Scanner;

public class MainRentalMobil {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        RentalMobil rental = new RentalMobil();

        System.out.print("Masukkan ID Sewa        : ");
        rental.setIdSewa(input.nextLine());

        System.out.print("Masukkan Nama Penyewa   : ");
        rental.setNamaPenyewa(input.nextLine());

        System.out.print("Masukkan Jenis Mobil    : ");
        rental.setJenisMobil(input.nextLine());

        System.out.print("Masukkan Lama Sewa      : ");
        rental.setLamaSewa(input.nextInt());

        rental.hitungBiaya();

        System.out.println("\n===== DATA RENTAL MOBIL =====");
        System.out.println("ID Sewa          : " + rental.getIdSewa());
        System.out.println("Nama Penyewa     : " + rental.getNamaPenyewa());
        System.out.println("Jenis Mobil      : " + rental.getJenisMobil());
        System.out.println("Lama Sewa        : " + rental.getLamaSewa() + " hari");
        System.out.println("Harga Sewa/Hari  : Rp " + rental.getHargaSewa());
        System.out.println("Biaya Sewa       : Rp " + rental.getBiayaSewa());
        System.out.println("Diskon           : Rp " + rental.getBiayaTambahan());
        System.out.println("Total Bayar      : Rp " + rental.getTotalBayar());
    }
}
