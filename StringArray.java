package TUGAS;

import java.util.Arrays;

public class StringArray {
     public static void main(String[] args){
        // REF YT KELAS TERBUKA

        // MANIPULASI STRING 
        String kalimat = " Hallo ini tugas java pertama saya ";

        System.out.print("= = = =  MANIPULASI STRING = = = =\n\n");
        // substring = mengambil sebagian dari string berdasarkan indeks awal dan akhir yang diberikan.
        System.out.print("1. menggunakan subtring\n");
        String kata = kalimat.substring(10, 15);
        System.out.println(kata);

        // replace = mengganti semua kemunculan karakter atau substring tertentu dengan karakter atau substring baru.
        System.out.print("\n2. menggunakan replace\n");
        String kata2 = kalimat.replace("saya", "ama");
        System.out.println(kata2);

        // compare 
        System.out.print("\n3. menggunakan compare\n");
        String motor1 = "yamaha";
        String motor2 = "honda";
        System.out.println(motor1.compareTo(motor2));

        // contains = memeriksa apakah sebuah substring ada dalam string.
        System.out.print("\n4. menggunakan contains\n");
        boolean ada = kalimat.contains("java");
        System.out.println("Apakah ada kata 'java'? " + ada); 

        // trim = enghapus spasi di awal dan akhir string.
        System.out.print("\n5. menggunakan trim\n");
        String hasil = kalimat.trim();
        System.out.println(hasil); 


        // MANIPULASI ARRAY
        int[] angka = {1, 2, 3, 4, 5};
        System.out.print("\n\n= = = =  MANIPULASI ARRAY = = = =\n\n");
        //copyOfRange = Menyalin bagian dari array ke array baru berdasarkan rentang indeks yang ditentukan.
        System.out.print("1. menggunakan copyOfRange\n");
        int[] salinan = Arrays.copyOfRange(angka, 1, 4); 
        System.out.println(Arrays.toString(salinan)); 

        // stream = Mengonversi array ke stream untuk operasi pemrosesan data seperti filter, map, dan reduce.
        System.out.print("\n2. menggunakan stream\n");
        int jumlah = Arrays.stream(angka).sum();
        System.out.println("Jumlah: " + jumlah); 

        // parallelSort = mengurutkan array secara paralel
        System.out.print("\n3. menggunakan parallelSort\n");
        int[] array = {5, 2, 8, 1, 3};
        Arrays.parallelSort(array);
        System.out.println(Arrays.toString(array));

        // setAll mengganti semua elemen dgn nilai baru
        System.out.print("\n4. menggunakan setAll\n");
        // Mengganti setiap elemen dengan nilai 0
        Arrays.setAll(angka, i -> 0);
        System.out.println("Array after replaceAll: " + Arrays.toString(angka));


        // Mengubah array multidimensi menjadi string
        System.out.print("\n5. menggunakan deepToString\n");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        String matrixString = Arrays.deepToString(matrix);
        System.out.println("Multidimensional array as string: " + matrixString);
    

     }
}
