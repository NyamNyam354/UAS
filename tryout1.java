import java.util.Scanner;
public class tryout1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nama Pegawai Magang : ");
        String nama = sc.nextLine();
        System.out.print("Nilai Disiplin : ");
        int nilaiDis = sc.nextInt();
        System.out.print("Nilai Kinerja : ");
        int nilaiKin = sc.nextInt();

        double na = (nilaiDis * 40/100) + (nilaiKin * 60/100);

        String predikat = "";
        if (na >= 85) {
            predikat = "Sangat Baik";
        }else if (na >= 75) {
            predikat = "Baik";
        }else if (na >= 60) {
            predikat = "Cukup";
        }else if (na >= 50) {
            predikat = "Kurang";
        }else{
            predikat = "Tidak Lulus";
        }

        System.out.println();

        System.out.println("Nama Pegawai Magang : " + nama);
        System.out.println("Nilai Akhir : " + na);
        System.out.println("Predikat : " + predikat);
        sc.close();
    }
}
