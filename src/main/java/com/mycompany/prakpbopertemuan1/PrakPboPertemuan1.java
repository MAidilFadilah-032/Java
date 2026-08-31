package com.mycompany.prakpbopertemuan1;

import java.util.ArrayList;
import java.util.Scanner;

public class PrakPboPertemuan1 {

    public static void main(String[] args) {
        ArrayList<Integer> ListId = new ArrayList<>();
        ArrayList<String> ListJudul = new ArrayList<>();
        ArrayList<Integer> ListStok = new ArrayList<>();
        
        ListId.add(1);
        ListJudul.add("Novel Ngawi");
        ListStok.add(1);
        
        Scanner scanner = new Scanner(System.in);
        
        boolean berjalan = true;
        
        while(berjalan) {
        
        System.out.println("Manajemen Perpustakaan");
        System.out.println("1. Tambah");
        System.out.println("2. Tampilkan");
        System.out.println("3. Hapus");
        System.out.println("4. Update");
        System.out.println("5. Keluar");
        System.out.println("Pilih Menu: ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();
        
        switch(pilihan){
            case 1 ->{
                System.out.print("ID Buku: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("Judul Buku: ");
                String judul = scanner.nextLine();
                
                System.out.print("Stok Buku: ");
                int stok = scanner.nextInt();
                
                ListId.add(id);
                ListJudul.add(judul);
                ListStok.add(stok);
                
                System.out.print("Data Berhasil DItambah");
            }
            case 2 ->{
                for (int i = 0; i<ListId.size(); i++){
                    System.out.println("ID Buku:" + ListId.get(i));
                    System.out.println("Judul Buku:" + ListJudul.get(i));
                    System.out.println("Stok Buku:" + ListStok.get(i));
                }
           }
            case 5 ->{
                berjalan = false;
            }
            default -> System.out.print("Tidak Tersedia");
       }
       
       }   
       
    }
}