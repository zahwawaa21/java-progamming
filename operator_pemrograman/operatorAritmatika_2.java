package operator_pemrograman;
// cara dalam pemrograman untuk mengelompokkan dan mendistribusikan kode  
import java.io.*;
// mengimpor semua kelas dan interface yang ada dalam package
public class operatorAritmatika_2 {
    // deklarasi kelas yang dapat digunakan oleh semua bagian dari program  
    public static void main(String[] args) throws IOException {
        // digunakan untuk mendefinisikan metode atau variabel yang dapat diakses dari mana saja 
         BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
         // di gunakan untuk membaca input dalam bentuk 1 baris

         System.out.print("Inputkan nilai a: ");
         // untuk mencetak hasil yang di perintahkan 
         int a = Integer.parseInt(input.readLine());
         // di gunakan untuk membaca input, kemudian string berubah ke int dan menyimpan variabel a
         System.out.print("Inputkan nilai b: ");
         // untuk mencetak hasil yang di perintahkan
         int b = Integer.parseInt(input.readLine());
         // digunakan untuk membaca input, kemudian string berubah ke int dan menyimpan variabel b
         System.out.print("Inputkan nilai c: ");
         // untuk mencetak hasil yang di perintahkan
         int c = Integer.parseInt(input.readLine());
         // di gunakan untuk membaca input, kemudian string berubah ke int dan menyimpan variabel c
         int hasil = a + b * c;
         // di gunakan untuk membaca input,dsan memunculkan hasil dari a =b * c
         System.out.println("\nMaka Hasil Perhitungan = " + hasil);
         // untuk mencetak hasil yang di perintahkan
    }
}
