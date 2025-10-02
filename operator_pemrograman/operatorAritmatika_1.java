package operator_pemrograman;
// cara dalam pemrograman untuk mengelompokkan dan mendistribusikan kode
import java.util.Scanner;
// kelas di java yang memungkinkan program untuk membaca input atau pengguna 
// dengan cara yang mudah atau fleksibel

public class operatorAritmatika_1 {
    public static void main(String[] args) {
    // deklarasi kelas yang dapat digunakan oleh semua bagian dari program
        Scanner input = new Scanner(System.in);
        // metode yang umum untuk mengambil data dari pengguna saat program berjalan 
        System.out.print("Inputkan alas: ");
        // untuk mencetak hasil yang di perintahkan
        int alas = input.nextInt();
        // bahasa pemrograman untuk perintah membaca input

        System.out.print("Inputkan tinggi: ");
        // untuk mencetak hasil yang di perintahkan
        int tinggi = input.nextInt();
        // bahasa pemrograman untuk perintah membaca input 

        double luasSegitiga = 0.5 * (alas * tinggi);
        // perintah untuk mengkalikan yang di ingin
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
        // untuk mencetak hasil yang input
    }
}
