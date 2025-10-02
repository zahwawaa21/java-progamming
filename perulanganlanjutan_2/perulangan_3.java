package perulanganlanjutan_2;

public class perulangan_3 {
    public static void main(String[] args) {
        int deret = 1;
        int deretsebelumnya = 1;
        int penjumlah = 0;

        while (true) {
            System.out.print(deret + " ");
            deret = deretsebelumnya + penjumlah;
            penjumlah = deretsebelumnya;
            deretsebelumnya = deret;
            if (deret >= 200) {
                break;
            }
        }
    }
}
