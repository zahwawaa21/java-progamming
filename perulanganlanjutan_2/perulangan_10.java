package perulanganlanjutan_2;

public class perulangan_10 {
    public static void main(String[] args) {
        Scanner input = new Scann er(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; 1 <= n; i++) {
            for (int j = 1; <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
        }
    }
}