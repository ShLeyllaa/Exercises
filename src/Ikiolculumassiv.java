public class Ikiolculumassiv {
    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int cem = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                cem += array[i][j];
            }
        }
        System.out.println("Butun elementlerin cemi: " + cem);
    }
}
