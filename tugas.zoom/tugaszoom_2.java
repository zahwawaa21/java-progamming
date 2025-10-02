package tugas.zoom;

public class tugaszoom_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("PT.Humma Tech.");
        System.out.println("============");
        System.out.print("Apakah anda bersedia bekerja di PT.Humma Tech? : ");
        String a = input.nextLine();
        System.out.print("Apakah anda bersedia pada bidang kerja sebagai helper? : ");
        String b = input.next();

        String hasil;
    
}        if (a != "ya" && b != "ya") {
             System.out.println("Selamat anda diterima diperusahaan PT.Humma Tech.");
        } else {
            System.out.println("Maaf anda belum diterima.");
        }
