import java.util.ArrayList;
import java.util.Scanner;

public class ITHB {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
        ArrayList<MK> daftarMatkul = new ArrayList<>();
        ArrayList<Relasi> daftarKRS = new ArrayList<>();

        int pilih;

        do {

            System.out.println("\n=== MENU KRS ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tambah Mata Kuliah");
            System.out.println("3. Ambil Mata Kuliah (KRS)");
            System.out.println("4. List berdasarkan Mata Kuliah");
            System.out.println("5. List berdasarkan Mahasiswa");
            System.out.println("6. Input Nilai");
            System.out.println("0. Keluar");

            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                // ===== MAHASISWA =====
                case 1:
                    System.out.print("NIM: ");
                    String nim = input.nextLine();

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Status (aktif/tidak): ");
                    String status = input.nextLine();

                    daftarMahasiswa.add(new Mahasiswa(nim, nama, status));
                    break;

                // ===== MATA KULIAH =====
                case 2:
                    System.out.print("Kode: ");
                    String kode = input.nextLine();

                    System.out.print("Nama MK: ");
                    String namaMK = input.nextLine();

                    System.out.print("Status (aktif/tidak): ");
                    String statusMK = input.nextLine();

                    daftarMatkul.add(new MK(kode, namaMK, statusMK));
                    break;

                // ===== KRS =====
                case 3:

                    System.out.println("\nMahasiswa:");
                    for (int i = 0; i < daftarMahasiswa.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarMahasiswa.get(i).Nama);
                    }

                    System.out.print("Pilih mahasiswa: ");
                    int mhsIndex = input.nextInt() - 1;

                    System.out.println("\nMata Kuliah:");
                    for (int i = 0; i < daftarMatkul.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarMatkul.get(i).Nama);
                    }

                    System.out.print("Pilih matkul: ");
                    int mkIndex = input.nextInt() - 1;

                    Mahasiswa mhs = daftarMahasiswa.get(mhsIndex);
                    MK mk = daftarMatkul.get(mkIndex);

                    // VALIDASI STATUS
                    if (!mhs.Status.equalsIgnoreCase("aktif")) {
                        System.out.println("Mahasiswa tidak aktif!");
                        break;
                    }

                    if (!mk.Status.equalsIgnoreCase("aktif")) {
                        System.out.println("Mata kuliah tidak aktif!");
                        break;
                    }

                    daftarKRS.add(new Relasi(mhs, mk, 0));
                    System.out.println("KRS berhasil ditambahkan!");
                    break;

                // ===== LIST BY MATA KULIAH =====
                case 4:

                    System.out.println("\nMata Kuliah:");
                    for (int i = 0; i < daftarMatkul.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarMatkul.get(i).Nama);
                    }

                    System.out.print("Pilih: ");
                    int pilihMK = input.nextInt() - 1;

                    MK mkDipilih = daftarMatkul.get(pilihMK);

                    System.out.println("\nMahasiswa di " + mkDipilih.Nama);

                    for (Relasi k : daftarKRS) {
                        if (k.mk == mkDipilih) {
                            System.out.println(
                                    k.mhs.NIM + " - " +
                                    k.mhs.Nama + " | Nilai: " +
                                    k.nilai
                            );
                        }
                    }
                    break;

                // ===== LIST BY MAHASISWA =====
                case 5:

                    System.out.println("\nMahasiswa:");
                    for (int i = 0; i < daftarMahasiswa.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarMahasiswa.get(i).Nama);
                    }

                    System.out.print("Pilih: ");
                    int pilihMhs = input.nextInt() - 1;

                    Mahasiswa mhsDipilih = daftarMahasiswa.get(pilihMhs);

                    System.out.println("\nMatkul milik " + mhsDipilih.Nama);

                    for (Relasi k : daftarKRS) {
                        if (k.mhs == mhsDipilih) {
                            System.out.println(
                                    k.mk.Kode + " - " +
                                    k.mk.Nama + " | Nilai: " +
                                    k.nilai
                            );
                        }
                    }
                    break;

                // ===== INPUT NILAI =====
                case 6:

                    for (int i = 0; i < daftarKRS.size(); i++) {
                        System.out.println((i + 1) + ". " +
                                daftarKRS.get(i).mhs.Nama + " - " +
                                daftarKRS.get(i).mk.Nama);
                    }

                    System.out.print("Pilih KRS: ");
                    int idx = input.nextInt();

                    System.out.print("Nilai: ");
                    double nilai = input.nextDouble();

                    daftarKRS.get(idx - 1).nilai = nilai;
                    break;

            }

        } while (pilih != 0);

        input.close();
    }
}