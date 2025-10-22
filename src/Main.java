public class Main {
    public static void main(String[] args) {
        int[] array = {2, -6, 5, 7, -2, 4};

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) {
                array[i] += 2;
            }
        }
        System.out.println("Yeni array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}