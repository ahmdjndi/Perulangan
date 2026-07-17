import java.util.Scanner;
public class TicketBioskop01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int jumlahBeli, hargaTicket = 50000;
        double hargaTotal, diskon, hargaStlhDiskon;

        do {
            System.out.print("masukkan jumlah ticket yang akan dibeli: ");
            jumlahBeli = input.nextInt();
            
            if (jumlahBeli > 4) {
                diskon = 0.10;
                if (jumlahBeli > 10) {
                    diskon = 0.15;
                }
                hargaStlhDiskon = hargaTicket - (hargaTicket * diskon);
                hargaTotal = jumlahBeli * hargaStlhDiskon;
                System.out.println("diskon     : " +diskon);
                System.out.println("total harga: " +hargaTotal);
                break;
            } else if (jumlahBeli < 0) {
                System.out.println("mohon masukkan jumlah dengan benar, silahkan coba lagi.");
            }
            
            
        } while (true);
        input.close();
    }
}
