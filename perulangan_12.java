public class perulangan_12 {
    
    import java.util.Scanner;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ganjil = "";
        String genap = "";

        System.out.print("Inputkan panjang deret: ");
        int deret = input.nextInt();

        int i = 1;
        do {
            if (1 % 2 == 1) {
                ganjil = ganjil + i + " ";
            } else {
                genap = genap + i + " ";
            }
            i++;
        } while (i <= deret);
         
        System.out.println("Bilangan GANJIL: " + ganjil);
        Syste.out.println(*"Bilangan GENAP: " + genap);
    }
}
