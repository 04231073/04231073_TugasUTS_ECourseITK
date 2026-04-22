import java.util.ArrayList;
import java.util.List;

public class KelasKursus {
    private String namaKursus;
    private int kapasitasMaksimal;
    private Instruktur pengajar;
    private List<Peserta> daftarSiswaAktif;

    public KelasKursus(String namaKursus, int kapasitasMaksimal, Instruktur pengajar) {
        this.namaKursus = namaKursus;
        this.kapasitasMaksimal = kapasitasMaksimal;
        this.pengajar = pengajar;
        this.daftarSiswaAktif = new ArrayList<>();
    }

    public void daftarPeserta(Peserta p) {
        // ATURAN BISNIS: Cek Kuota
        if (daftarSiswaAktif.size() < kapasitasMaksimal) {
            daftarSiswaAktif.add(p);
            System.out.println("BERHASIL: " + p.getNama() + " telah terdaftar di kelas " + namaKursus);
        } else {
            // ATURAN BISNIS: Penolakan jika penuh
            System.out.println("DITOLAK: Maaf " + p.getNama() + ", kuota kelas " + namaKursus + " sudah penuh!");
        }
    }

    public void tampilkanInfoKelas() {
        System.out.println("\n=== Info Kelas " + namaKursus + " ===");
        System.out.println("Instruktur: " + pengajar.getNama());
        System.out.println("Kapasitas: " + kapasitasMaksimal);
        System.out.println("Jumlah Siswa Aktif: " + daftarSiswaAktif.size());
        System.out.println("Daftar Siswa:");
        for (Peserta s : daftarSiswaAktif) {
            System.out.println("- " + s.getNama() + " (" + s.getNim() + ")");
        }
    }
}
