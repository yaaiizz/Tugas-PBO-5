import java.util.Scanner;

public class PotongPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Total pembelian Rp. = ");
        double total = input.nextDouble();
        double potongan;

        if (total < 50000) {
            potongan = 0.05 * total;
        } else {
            potongan = 0.20 * total;
        }

        double bayar = total - potongan;

        System.out.println("Besarnya potongan Rp. " + potongan);
        System.out.println("Jumlah yang harus dibayarkan Rp. " + bayar);
    }
}
