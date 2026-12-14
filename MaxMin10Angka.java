package pertemuan5;

import java.util.Scanner;

public class MaxMin10Angka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan ke-1: ");
        int angka = input.nextInt();
        int max = angka;
        int min = angka;

        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            angka = input.nextInt();

            if (angka > max) {
                max = angka;
            }
            if (angka < min) {
                min = angka;
            }
        }

        System.out.println("Bilangan terbesar : " + max);
        System.out.println("Bilangan terkecil : " + min);
    }
}
