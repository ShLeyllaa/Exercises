import java.util.Scanner;

public class Natural {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Natural ededi daxil et: ");
        int n = scanner.nextInt();

        int say = 0;

        while (n != 1) {

            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = n + 1;
            }
            say++;
        }
        System.out.println("Deyisiklerin sayi: " + say);
    }
}