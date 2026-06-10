public class utility{

    public static void printMHS(Mahasiswa mhs){
        System.out.print(mhs.NIM + " - " + mhs.Nama + " - " + mhs.Status );
    }
    public static void printMatKul(MK M){
        System.out.print(M.Kode + " - " + M.Nama + " - " + M.Status );
    }
    public static void printKRS(Relasi krs) {
        System.out.println(
                krs.mhs.NIM + " - " +
                krs.mhs.Nama + " | " +
                krs.mk.Kode + " - " +
                krs.mk.Nama + " | Nilai: " +
                krs.nilai
        );
    }
}