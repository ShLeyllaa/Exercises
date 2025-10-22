import java.util.Scanner;

public class Ucbucaq {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Matrisin olcusunu daxil et: ");
        int n = scanner.nextInt();
        int[][] array =new int[n][n];

        for (int i = 0; i< n; i++) {
            for (int j = 0; j < n; j++) {
                if (i < j) {
                    array[i][j] = 1;
                } else {
                    array[i][j] = 0;
                }
            }
        }

            System.out.println("Array: ");
            for (int i = 0; i < n; i++){
                for (int j =  0; j< n; j++){
                    System.out.print(array[i][j]+ " ");
                }
                System.out.println();
            }
        }

    }

