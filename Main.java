public class Main {
    public static void main(String[] args) {
        // 1. Buat Instruktur
        Instruktur pakDosen = new Instruktur("Budi Santoso", "Pemrograman Java");

        // 2. Buat Kelas Kursus dengan kapasitas 2 orang
        KelasKursus kelasJava = new KelasKursus("Pelatihan Java ITK", 2, pakDosen);

        // 3. Buat 3 Peserta
        Peserta p1 = new Peserta("Radja", "04231073");
        Peserta p2 = new Peserta("Andi", "04231001");
        Peserta p3 = new Peserta("Bunga", "04231005");

        // 4. Proses Pendaftaran
        System.out.println("--- Proses Pendaftaran E-Course ITK ---");
        kelasJava.daftarPeserta(p1); // Berhasil
        kelasJava.daftarPeserta(p2); // Berhasil
        kelasJava.daftarPeserta(p3); // Seharusnya DITOLAK karena kapasitas cuma 2

        // 5. Tampilkan Hasil Akhir
        kelasJava.tampilkanInfoKelas();
    }
}
