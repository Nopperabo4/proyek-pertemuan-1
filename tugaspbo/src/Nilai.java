
public class Nilai{
    String npm;
    String nama;
    double absen;
    double tugas;
    double uts;
    double uas;

    double hitungNilaiAkhir(){
        return (absen * 0.1) + (tugas * 0.2) + (uts * 0.3) + (uas * 0.4);
    }

    void cetakNilai() {
        System.out.println("\nData Nilai Mahasiswa");
        System.out.println("NPM              : " + npm);
        System.out.println("Nama             : " + nama);
        System.out.println("Nilai Absen[10%] : " + absen);
        System.out.println("Nilai Tugas[20%] : " + tugas);
        System.out.println("Nilai UTS [30%]  : " + uts);
        System.out.println("Nilai UAS [40%]  : " + uas);
        System.out.println("Nilai Akhir      : " + hitungNilaiAkhir());
    }
}
