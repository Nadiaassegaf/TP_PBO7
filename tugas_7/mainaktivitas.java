package tugas_7;

public class mainaktivitas {
    public static void main(String[] args) {

        // Membuat objek
        dosen d = new dosen("Dr. Budi Santoso");
        Mahasiswa2 m = new Mahasiswa2("Nadia Assegaf");
        staff s = new staff("Pak Andi");

        // Menampilkan data aktivitas masing-masing
        d.tampilkanAktivitas();
        m.tampilkanAktivitas();
        s.tampilkanAktivitas();
    }
}