
package tugas_7;


public class SumpahPemuda {

    // Konstruktor menampilkan kalimat pembuka
    public SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    // Method untuk menampilkan sumpah pertama
    void sumpahPertama() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }

    // Method untuk menampilkan sumpah kedua
    void sumpahKedua() {
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
    }

    // Method untuk menampilkan sumpah ketiga
    void sumpahKetiga() {
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {

        // Membuat objek → otomatis memanggil konstruktor
        SumpahPemuda sp = new SumpahPemuda();

        // Memanggil method-method
        sp.sumpahPertama();
        sp.sumpahKedua();
        sp.sumpahKetiga();
    }
}
