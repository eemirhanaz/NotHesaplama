import java.util.Scanner;

public class NotHesaplama {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ders sayisi: ");
        int n = sc.nextInt();

        double toplam = 0;

        for (int i = 0; i < n; i++) {

            System.out.println((i + 1) + ". ders");

            System.out.print("Vize: ");
            double v = sc.nextDouble();

            System.out.print("Final: ");
            double f = sc.nextDouble();

            double ort = (v * 0.4) + (f * 0.6);
            System.out.println("Ortalama: " + ort);

            toplam = toplam + ort;
        }

        double genel = toplam / n;

        System.out.println("\nGenel ortalama: " + genel);

        if (genel >= 50) {
            System.out.println("Gecti");
        } else {
            System.out.println("Kaldi");
        }

        sc.close();
    }
}