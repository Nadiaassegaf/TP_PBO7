
package tugas_7;


public class Rekursif {

    // method rekursif
    static int faktorial(int n) {
        if (n == 1) {
            return 1;               // kondisi berhenti
        } else {
            return n * faktorial(n - 1);   // memanggil dirinya sendiri
        }
    }

    public static void main(String[] args) {

        int angka = 5;
        int hasil = faktorial(angka);

        System.out.println("Faktorial dari " + angka + " adalah: " + hasil);
    }
}

