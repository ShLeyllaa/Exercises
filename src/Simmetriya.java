public class Simmetriya {
    public static void main(String[] args) {
        int n = 1235321;
        String s = String.valueOf(n);
        int say = 0;

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) == s.charAt(s.length() - 1 - i)) {
                say++;
            }
        }

        if (s.length() % 2 != 0) {
            say++;
        }

        System.out.println("Simmetriya dərəcəsi: " + say);
    }
}
