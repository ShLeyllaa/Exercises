public class Setir_sutun {
    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
        };

        System.out.println("Setirlerin cemi: ");
        for (int i = 0; i < array.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < array[i].length; j++) {
                rowSum += array[i][j];
            }
            System.out.println("Setir" + (i + 1) + " : " + rowSum);
        }

        System.out.println("Sutunlarin sayi: ");
        for (int j = 0; j < array[0].length; j++) {
            int colSum = 0;
            for (int i = 0; i < array.length; i++) {
                colSum += array[i][j];
            }
            System.out.println("Sutun" + (j + 1) + " : " + colSum);
        }


    }
}
