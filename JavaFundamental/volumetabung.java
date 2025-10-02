package JavaFundamental;

import java.util.Scanner;

public class volumetabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jari-jari dan tinggi
        System.out.print("Masukkan jari-jari tabung: ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung: ");
        double t = input.nextDouble();

        // Hitung volume
        double volume = Math.PI * r * r * t;

        // Output hasil
        System.out.println("Volume tabung = " + volume);
    }
}

