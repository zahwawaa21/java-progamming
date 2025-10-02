package Materi4;
import javax.swing.JOptionPane;
public class tugas_4 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("nama lengkap");
        String nis = JOptionPane.showInputDialog("NIS");
        int umur = Integer.parseInt(JOptionPane.showInputDialog("umur"));

        // menampilkan output
        System.out.println("======= Output =======");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("NIS: " + nis);
        System.out.println("Umur: " + umur + " tahun");
    }
}