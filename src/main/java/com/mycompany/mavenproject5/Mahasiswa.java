package com.mycompany.mavenproject5;
public class Mahasiswa {
    
    
    String nama;
    long nim;
    String jurusan;
    double ipk;
    
    
    public Mahasiswa() {
        this.nama = "Tidak Diketahui";
        this.nim = 0;
        this.jurusan = "Tidak Diketahui";
        this.ipk = 0.0;
    }
    
    
    public Mahasiswa(String nama, long nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }
    
    
    public void tampilkanInfo() {
        System.out.println("===== Data Mahasiswa =====");
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
    }
    
    public void sapa() {
        System.out.println("Halo, perkenalkan nama saya " + nama + " dari jurusan " + jurusan);
    }
    
    
    public String getNama() {
        return nama;
    }
    
    public long getNim() {
        return nim;
    }
    
    public String getStatus() {
        if (ipk >= 3.5) {
            return "Cumlaude";
        } else if (ipk >= 3.0) {
            return "Sangat Memuaskan";
        } else if (ipk >= 2.5) {
            return "Memuaskan";
        } else {
            return "Cukup";
        }
    }
    
    public double getIpk() {
        return ipk;
    }
}