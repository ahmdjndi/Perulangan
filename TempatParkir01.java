import java.util.Scanner;
public class TempatParkir01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jenis, durasi, total = 0;
        do {
            System.out.println("masukkan jenis kendaraan");
            System.out.println("1. Mobil");
            System.out.println("2. Motor");
            System.out.println("0. keluar");
            System.out.print("pilih angka: ");
            jenis = sc.nextInt();

            switch (jenis) {
                case 1:
                    System.out.print("Mohon masukkan durasi (jam): ");
                    durasi = sc.nextInt();
                    total = durasi * 3000;
                    if (durasi > 5) {
                        total = 12500;
                    }
                    System.out.println("total biaya anda adalah: Rp." +total+ ",-");
                    break;
                case 2:
                    System.out.print("mohon masukkan durasi (jam): ");
                    durasi = sc.nextInt();
                    total = durasi * 2000;
                    if (durasi > 5) {
                        total = 12500;
                    }
                    System.out.println("total biaya anda adalah: Rp." +total+ ",-");
                    break;
            }
            
        } while (jenis != 0);
        System.out.println("terimakasih sudah menggunakan layanan kami");
        sc.close();
    }
}