public class Day90 {

    // method dengan parameter dan nilai kembalian
    static int kuadrat(int angka) {
        return angka * angka;
    }

    // method dengan parameter, tanpa nilai kembalian
    static void cetakHari(int hari) {
        System.out.println("Hari ke-" + hari + " dari 100 days coding");
    }

    public static void main(String[] args) {
        cetakHari(90);

        int hasil = kuadrat(9);
        System.out.println("Kuadrat dari 9 = " + hasil);
    }
}
