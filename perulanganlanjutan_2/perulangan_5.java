package perulanganlanjutan_2;

public class perulangan_5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i >= 6 && i <= 15) {
                continue;
            }
            System.out.print(i + "\t");
        }
    }
}