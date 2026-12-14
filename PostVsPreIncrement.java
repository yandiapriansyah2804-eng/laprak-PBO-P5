package pertemuan5;

public class PostVsPreIncrement {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("=== Pakai i++ (post-increment) ===");
        while (i < 3) {
            System.out.println("Nilai i++ : " + (i++));
        }

        int j = 0;
        System.out.println("\n=== Pakai ++j (pre-increment) ===");
        while (j < 3) {
            System.out.println("Nilai ++j : " + (++j));
        }
    }
}