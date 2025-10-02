package operator_Assigment;

import java.util.Scanner;

public class operator_logika12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        // seleksi pengawal mengsyarat tinngi minimal 160 dan nilai UN minimal 80
        // variabel ini adalah tinggi dan nilai UN dari calon pegawai yang ikut seleksi
        System.out.print("tinggi badan calon pegawai: ");
        int tinggi = input.nextInt();
        System.out.print("nilai UN calon pegawai: ");
        int nilaiUN = input.nextInt();
        // karena aturannya tinggi minimal 60 dan nilai UN minimal 80
        // maka aturan tersebut menjadi pembanding 
        // yang mana keduanya syarat tertentu dihubungkan dengan operator logika AND
        boolean hasilseleksi = (tinggi >= 160) && (nilaiUN>= 80);
        System.out.println("hasil seleksi pegawai:" + hasilseleksi);
    }
}
