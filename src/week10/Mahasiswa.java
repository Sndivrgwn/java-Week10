/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week10;

/**
 *
 * @author W0508
 */
public class Mahasiswa {
    private String nama;
    private int umur;
    private double ipk;
    
    //overloading constructor
    public Mahasiswa() {
        this.nama = "Unknown";
        this.umur = 0;
        this.ipk = 0.0;
        System.out.println("Constructor default dipanggil");
        System.out.println("");
    }
    
    public Mahasiswa(String nama) {
        this.nama = nama;
        this.umur = 0;
        this.ipk = 0.0;
        System.out.println("Constructor dengan 1 parameter (string) dipanggil");
        System.out.println("");
    }
    
    public Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        this.ipk = 0.0;
        System.out.println("Constructor dengan 2 parameter (string, int) dipanggil");
        System.out.println("");
    }
    
    public Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        this.umur = 0;
        this.ipk = ipk;
        System.out.println("Constructor dengan 2 parameter (string, double) dipanggil");
        System.out.println("");
    }
    
    public Mahasiswa( int umur, String nama) {
        this.nama = nama;
        this.umur = umur;
        this.ipk = 0.0;
        System.out.println("Constructor dengan 2 parameter (int, string) dipanggil (urutan berubah)");
        System.out.println("");
    }
    
    public void tampilkan() {
        System.out.println("nama: " + nama + " Umur: " + umur + " IPK: " + ipk);
        System.out.println("");
    }
    
    //==================overloading method=================
    
    //berbeda jumlah parameter
    public void cetak() {
        System.out.println("cetak tanpa parameter");
        System.out.println("");
    }
    
    public void cetak(String pesan) {
        System.out.println("cetak dengan 1 parameter: " + pesan);
        System.out.println("");
    }
    
    public void cetak(String pesan, int kali) {
        for(int i = 0; i < kali; i++) {
            System.out.println("Cetak ke-" + (i+1) + ": " + pesan);
            System.out.println("");
        }
    }
    
    //berbeda tipe data
    public void proses(int nilai) {
        System.out.println("proses dengan int: " + nilai);
    }
    
    public void proses(double nilai) {
        System.out.println("proses dengan double: " + nilai);
    }
    
    public void proses(boolean nilai) {
        System.out.println("proses dengan boolean: " + nilai);
    }
    
    //berbeda urutan tipedata
    public void urut(String a, int b) {
        System.out.println("Urutan (String, int): a=" + a +", b=" +b);
    }
    
    public void urut(int b, String a) {
        System.out.println("Urutan (int, String): b=" + b +", a=" +a);
    }
}
