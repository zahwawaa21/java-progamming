package perulanganlanjutan_2;

 import java.util.Scanner;

public class perulangan_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();
         
        System.out.println("Output: ");
        for (int i = 1; 1 <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("*  ");
            }
            System.out.println();
        }
    }
}