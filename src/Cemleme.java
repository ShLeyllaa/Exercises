import java.util.Scanner;

public class Cemleme {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("a: ");
        int a = scanner.nextInt();
        System.out.println("b: ");
        int b = scanner.nextInt();

        int cem = 0;


        for (int i = a; i <= b; i++) {
            if (i % 2 != 0) {
                cem += i;
            }
        }
        System.out.println("Tek ededlerin cemi: " + cem);
    }
}
