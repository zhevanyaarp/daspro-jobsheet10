import java.util.Scanner;

public class Survei26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];

        System.out.println("--- INPUT HASIL SURVEI (Skala 1-5) ---");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                while (true) {
                    System.out.print("  Nilai Pertanyaan " + (j + 1) + " (1-5): ");
                    int nilai = sc.nextInt();
                    if (nilai >= 1 && nilai <= 5) {
                        survei[i][j] = nilai;
                        break;
                    } else {
                        System.out.println("  Input tidak valid! Masukkan angka 1 sampai 5.");
                    }
                }
            }
        }

        System.out.println("--- RATA-RATA SETIAP RESPONDEN ---");
        for (int i = 0; i < survei.length; i++) {
            double totalPerResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalPerResponden += survei[i][j];
            }
            double rataResponden = totalPerResponden / survei[i].length;
            System.out.println("Responden ke-" + (i + 1) + ": " + rataResponden);
        }

        System.out.println("--- RATA-RATA SETIAP PERTANYAAN ---");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPerPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPerPertanyaan += survei[i][j];
            }
            double rataPertanyaan = totalPerPertanyaan / survei.length;
            System.out.println("Pertanyaan ke-" + (j + 1) + ": " + rataPertanyaan);
        }

        sc.close();
    }
}