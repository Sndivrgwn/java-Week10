/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week10;

/**
 *
 * @author W0508
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("=== OVERLOADING CONSTRUCTOR === \n");
        
        Mahasiswa m1 = new Mahasiswa();
        m1.tampilkan();
        
        Mahasiswa m2 = new Mahasiswa("Nun");
        m2.tampilkan();
        
        Mahasiswa m3 = new Mahasiswa("Ani", 20);
        m3.tampilkan();
        
        Mahasiswa m4 = new Mahasiswa("Cindy", 3.8);
        m4.tampilkan();
        
        Mahasiswa m5 = new Mahasiswa(22, "Deny");
        m5.tampilkan();
        
        System.out.println("=== OVERLOADING METHOD");
        Mahasiswa demo = new Mahasiswa("demo", 19);
        
        demo.cetak();
        demo.cetak("Halo java");
        demo.cetak("Overloading", 5);
        
        demo.proses(10);
        demo.proses(3.14);
        demo.proses(true);
        
        demo.urut("String Dulu", 99);
        demo.urut(100, "Int dulu");
    }
    
}
