package TUGAS;

import java.util.*;

public class Kalkulator {
    public static void main(String[] args) {

        Scanner input;
        int angka1, angka2, pilih, hasil = 0;
        String operasi = "";

        input = new Scanner(System.in);
        
        System.out.println("= = = = = = KALKULATOR SEDERHANA = = = = = = ");
        System.out.println("= =                                      = = ");
        System.out.println("= = = = = = = = INPUT  ANGKA = = = = = = = = ");
        System.out.print("= = Input angka 1 = ");
        angka1 = input.nextInt();
        System.out.print("= = Input angka 2 = ");
        angka2 = input.nextInt();
        System.out.println("= = = = = PILIH OPERASI ARIMATIKA  = = = = = ");
        System.out.println("= =                                      = = ");
        System.out.println("= = 1 . Penjumlahan                      = = ");
        System.out.println("= = 2 . Pengurangan                      = = ");
        System.out.println("= = 3 . Perkalian                        = = ");
        System.out.println("= = 4 . Pembagian                        = = ");
        System.out.println("= =                                      = = ");
        System.out.println("= = = = = = = = = = = =  = = = = = = = = = = ");
        System.out.print("Pilih : ");
        pilih = input.nextInt();

        if(pilih == 1){
            operasi = "Penjumlahan";
            hasil = angka1 + angka2;
        } else if(pilih == 2){
            operasi = "Pengurangan";
            hasil = angka1 - angka2;
        } else if(pilih == 3){
            operasi = "Perkalian";
            hasil = angka1 * angka2;
        } else if(pilih == 4){
            operasi = "Pembagian";
            hasil = angka1 / angka2;
        }else {
            System.out.println("Invalid!!");
            return;
        }

        System.out.println("Hasil dari " +operasi +" " +angka1 +" dan " +angka2 +" adalah " +hasil);
    }
}
