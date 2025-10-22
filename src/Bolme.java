import java.util.Scanner;

public class Bolme {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Array olcusu daxil et: ");
        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Element" + (i + 1) + " : ");
            array[i] = scanner.nextInt();
        }
        int say = 0;
        int cem = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > 0 && array[i] % 6 == 0) {
                say++;
                cem += array[i];
            }
        }

        System.out.println("6- ya bolunenlerin sayi: " + say);
        System.out.println("6-ya bolunenlerin  cemi: " + cem);

    }
}
