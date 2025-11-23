package tugas_7;

public class TebakLahir {
    
//((bulan * 2 + 5) * 50 + tanggal) - 250
//→ hasilnya = bulan dan tanggal langsung dalam satu angka


    // method berparameter untuk menghitung kode lahir
    static int hitungKodeLahir(int bulan, int tanggal) {
        int hasil = ((bulan * 2 + 5) * 50 + tanggal) - 250;
        return hasil;
    }

    public static void main(String[] args) {

        // contoh: bulan 1, tanggal 14
        int bulan = 1;
        int tanggal = 14;

        int kode = hitungKodeLahir(bulan, tanggal);

        System.out.println("Hasil kode kelahiran = " + kode);
    }
}



