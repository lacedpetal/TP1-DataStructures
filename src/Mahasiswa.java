import java.util.Locale;

public class Mahasiswa {
    // Atribut bersifat private agar hanya dapat diakses melalui method
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor: mengisi data awal ketika objek dibuat
    public Mahasiswa(String nama, String nim,
                     String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk); // nilai IPK diperiksa melalui setter
    }

    // Getter NIM, digunakan untuk mencari mahasiswa
    public String getNim() {
        return nim;
    }

    // Getter IPK
    public double getIpk() {
        return ipk;
    }

    // Setter IPK: hanya menerima nilai 0.00 sampai 4.00
    public void setIpk(double ipk) {
        if (!(ipk >= 0.0 && ipk <= 4.0)) {
            throw new IllegalArgumentException("IPK di luar rentang");
        }
        this.ipk = ipk;
    }

    // Memperbarui IPK mahasiswa dengan nilai baru
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // Menampilkan data mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: "
                + String.format(Locale.US, "%.2f", getIpk()));
    }

    // Menampilkan status kelulusan (batas lulus IPK 3.00)
    public void cekKelulusan() {
        if (getIpk() >= 3.00) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Belum Lulus");
        }
    }

    // Menentukan predikat, diperiksa mulai dari rentang tertinggi
    public String hitungPredikat() {
        if (getIpk() >= 3.75) {
            return "Dengan Pujian";
        } else if (getIpk() >= 3.50) {
            return "Sangat Memuaskan";
        } else if (getIpk() >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }
}
