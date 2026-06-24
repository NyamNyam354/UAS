import java.util.Scanner;
import java.util.ArrayList;
public class latihan2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<Integer> na = new ArrayList<>();

static void input() {
    System.out.print("Masukkan Jumlah Mahasiswa: ");
    int jumlah = sc.nextInt();
    sc.nextLine();

    for (int i = 0; i < jumlah; i++) {
        System.out.print("Masukkan Nama Mhs: ");
        nama.add(sc.nextLine());

        System.out.print("Masukkan Nilai Akhir: ");
        na.add(sc.nextInt());

        sc.nextLine();
    }
}

static int avg() {
    int total = 0;
    for (Integer var : na) {
        total += var;
    }
    int rata2 = total/nama.size();
    return rata2;
}

static void output() {
    String status = "";
    int lulus = 0;
    for (int i = 0; i < nama.size(); i++) {
        if (na.get(i) > 60) {
            status = "LULUS";
            lulus++;
        } else {
            status = "TIDAK LULUS";
        }

        System.out.println(nama.get(i) + ", " + status);
    }

    System.out.println("Total Mhs Lulus = " + lulus);
}

    public static void main(String[] args) {
        input();
        avg();
        output();
    }
}
