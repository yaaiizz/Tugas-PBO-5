import java.util.Scanner;

public class KriteriaIMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Berat Badan (kg): ");
        double berat = input.nextDouble();
        System.out.print("Tinggi Badan (meter): "); // seperti 1,75 untuk 175 cm
        double tinggi = input.nextDouble();

        double imt = berat / (tinggi * tinggi);
        String kriteria;

        if (imt <= 18.4) {
            kriteria = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            kriteria = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            kriteria = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            kriteria = "Gemuk";
        } else {
            kriteria = "Sangat Gemuk";
        }

        System.out.println("IMT Anda: " + imt);
        System.out.println("Kriteria: " + kriteria);
    }
}
