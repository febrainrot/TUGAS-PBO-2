package com.mycompany.mavenproject5;
public class Main {
    public static void main(String[] args) {
        
        
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.tampilkanInfo();
        mhs1.sapa();
        System.out.println("Status  : " + mhs1.getStatus());
        
        System.out.println(); // spasi
        
        
        Mahasiswa mhs2 = new Mahasiswa("Ahmad Zainal Febryan", 2410010414L, "Teknik Informatika", 3.95);
        mhs2.tampilkanInfo();
        mhs2.sapa();
        System.out.println("Status  : " + mhs2.getStatus());
        System.out.println("Nama    : " + mhs2.getNama());
        System.out.println("NIM     : " + mhs2.getNim());
        System.out.println("IPK     : " + mhs2.getIpk());
    }
}