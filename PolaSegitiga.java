package pertemuan5;

public class PolaSegitiga {
    public static void main(String[] args) {
        int tinggiHalf = 5;

        System.out.println("=== Half Triangle ===");
        for (int i = 1; i <= tinggiHalf; i++) {
            for (int spasi = tinggiHalf - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }
            int bintang = 2 * i - 1;
            for (int j = 1; j <= bintang; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\n=== Full Triangle ===");
        int setengah = 3;
        for (int i = 1; i <= setengah; i++) {
            for (int spasi = setengah - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = setengah - 1; i >= 1; i--) {
            for (int spasi = setengah - i; spasi > 0; spasi--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}