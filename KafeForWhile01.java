import java.util.Scanner;
public class KafeForWhile01{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int kopi, teh, roti;
        String namaPelanggan;
        int hargaKopi = 12000, hargaTeh = 7000, hargaRoti = 20000;
        int totalHarga;
        do {
            System.out.print("masukkan nama pelanggan (ketik batal untuk keluar): ");
            namaPelanggan = input.nextLine();
            if (namaPelanggan.equalsIgnoreCase("batal")) {
                System.out.println("transaksi dibatalkan");
                break;
            }
            System.out.print("jumlah kopi: ");
            kopi = input.nextInt();
            System.out.print("jumlah teh: ");
            teh = input.nextInt();
            System.out.print("jumlah roti: ");
            roti = input.nextInt();
            totalHarga = (kopi * hargaKopi) + (teh * hargaTeh) + (roti * hargaRoti);
            System.out.println("Total yang harus dibayar: Rp." +totalHarga);
            input.nextLine();
        } while (true);

        System.out.println("Semua transaksi selesai.");
        input.close();
    }
}