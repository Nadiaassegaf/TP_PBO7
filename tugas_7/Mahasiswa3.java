package tugas_7;

import java.util.Scanner;

public class Mahasiswa3 {

    String nama;
    String npm;
    String kelas;

    // constructor menggunakan this
    public Mahasiswa3(String nama, String npm, String kelas) {
        this.nama = nama;     // this → menunjuk ke atribut class
        this.npm = npm;
        this.kelas = kelas;
    }

    // method menampilkan data
    void tampilkanData() {
        System.out.println("\n=== Data Mahasiswa ===");
        System.out.println("Nama  : " + this.nama); 
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // input data
        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelas = input.nextLine();

        // membuat objek mahasiswa
        Mahasiswa3 mhs = new Mahasiswa3(nama, npm, kelas);

        // menampilkan data
        mhs.tampilkanData();
    }
}
