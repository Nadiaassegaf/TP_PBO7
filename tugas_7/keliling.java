package tugas_7;

public class keliling {
    public static void main(String[] args) {

        // membuat objek
        PersegiPanjang pp = new PersegiPanjang();

        // mengisi nilai
        pp.panjang = 10;
        pp.lebar = 5;

        // memanggil method menghitung keliling
        double keliling = pp.hitungKeliling();

        // menampilkan hasil
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}
