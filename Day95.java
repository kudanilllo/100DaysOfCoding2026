import java.util.Scanner;

public class Day95 {

    // Method non-void: mengembalikan hasil penjumlahan
    static double tambah(double a, double b) {
        return a + b;
    }

    // Method non-void: mengembalikan hasil pengurangan
    static double kurang(double a, double b) {
        return a - b;
    }

    // Method non-void: mengembalikan hasil perkalian
    static double kali(double a, double b) {
        return a * b;
    }

    // Method non-void: mengembalikan hasil pembagian
    static double bagi(double a, double b) {
        if (b == 0) {
            System.out.println("Peringatan: pembagian dengan nol!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama : ");
        double x = input.nextDouble();
        System.out.print("Masukkan angka kedua   : ");
        double y = input.nextDouble();

        double hasilTambah = tambah(x, y);
        double hasilKurang = kurang(x, y);
        double hasilKali   = kali(x, y);
        double hasilBagi   = bagi(x, y);

        System.out.println("\n=== HASIL ===");
        System.out.println(x + " + " + y + " = " + hasilTambah);
        System.out.println(x + " - " + y + " = " + hasilKurang);
        System.out.println(x + " * " + y + " = " + hasilKali);
        System.out.println(x + " / " + y + " = " + hasilBagi);

        input.close();
    }
}
