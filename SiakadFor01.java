import java.util.Scanner;
public class SiakadFor01{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        double nilai, tertinggi = 0, terendah = 100;
        double jmlLulus = 0, jmlTidakLulus = 0, batasNilai = 60;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Masukkan Nilai Mahasiswa ke-" + i + ": ");
            nilai = input.nextDouble();

            if (nilai > tertinggi) {
                tertinggi = nilai;
            }
            if (nilai < terendah) {
                terendah = nilai;
            }
            if (nilai >= batasNilai) {
                jmlLulus++;
            }
            if (nilai < batasNilai) {
                jmlTidakLulus++;
            }
        }
        System.out.println("nilai tertinggi: " +tertinggi);
        System.out.println("nilai terendah: " +terendah);
        System.out.println("jumlah mahasiswa yang lulus: " +jmlLulus);
        System.out.println("jumlah mahasiswa yang tidak lulus: " +jmlTidakLulus);
        input.close();
    }
}