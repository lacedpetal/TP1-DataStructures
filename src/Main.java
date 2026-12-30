import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Array untuk menyimpan 5 objek mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001",
                "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002",
                "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003",
                "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004",
                "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005",
                "Akuntansi", 3.20);

        // Soal 1: menampilkan seluruh data menggunakan loop
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa mhs : daftar) {
            mhs.tampilkanInfo();
            System.out.println();
        }

        // Soal 2: mencari mahasiswa berdasarkan NIM dari pengguna
        Scanner scanner = new Scanner(System.in);
        Mahasiswa dipilih = null;
        while (dipilih == null) {
            System.out.print(
                    "Masukkan NIM mahasiswa yang ingin diupdate: ");
            String nim = scanner.nextLine().trim();
            for (Mahasiswa mhs : daftar) {
                if (mhs.getNim().equals(nim)) {
                    dipilih = mhs;
                }
            }
            if (dipilih == null) {
                System.out.println("NIM tidak ditemukan.");
            }
        }

        // Input IPK baru, diulang sampai nilainya valid
        while (true) {
            System.out.print("Masukkan IPK baru: ");
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                dipilih.updateIpk(Double.parseDouble(input));
                break;
            } catch (IllegalArgumentException e) {
                // Menangani huruf maupun angka di luar rentang
                System.out.println(
                        "IPK harus berupa angka 0.00 sampai 4.00.");
            }
        }
        scanner.close();

        System.out.println("Data berhasil diperbarui!");
        System.out.println();
        System.out.println("=== Data Mahasiswa ===");
        tampilkanLengkap(dipilih);

        // Soal 3: seluruh data beserta status dan predikat
        System.out.println();
        System.out.println("=== Predikat Seluruh Mahasiswa ===");
        for (Mahasiswa mhs : daftar) {
            tampilkanLengkap(mhs);
            System.out.println();
        }
    }

    // Menampilkan data, status kelulusan, dan predikat
    public static void tampilkanLengkap(Mahasiswa mhs) {
        mhs.tampilkanInfo();
        mhs.cekKelulusan();
        System.out.println("Predikat: " + mhs.hitungPredikat());
    }
}
