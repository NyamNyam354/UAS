import java.util.Scanner;
import java.util.ArrayList;

public class soal4D3 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> id = new ArrayList<>();
    static ArrayList<String> nama = new ArrayList<>();

    static void input() {
        System.out.println("===Tambah Anggota===");
        System.out.print("Masukkan Jumlah Data: ");
        int jumlah = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan ID: ");
            id.add(sc.nextLine());
            System.out.print("Masukkan Nama: ");
            nama.add(sc.nextLine());
        }
    }

    static void show() {
        System.out.println("===List Anggota===");
        if (id.isEmpty()) {
            System.out.println("Belum ada data anggota.");
        } else {
            for (int i = 0; i < id.size(); i++) {
                System.out.println(id.get(i) + ". " + nama.get(i));
            }

        }
    }

    static void search() {
        System.out.println("===Cari ID===");
        System.out.print("Masukkan ID Pengguna: ");
        String i = sc.nextLine();
        if (id.contains(i)) {
            int index = id.indexOf(i);
            System.out.println(id.get(index) + nama.get(index));
        } else {
            System.out.println("Data anggota tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        do {
            System.out.println("===Menu===");
            System.out.println("1. Tambah Anggota \n2. Tampilkan Semua Anggota \n3. Cari Anggota \n4. Keluar");
            System.out.print("Masukkan Menu: ");
            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    input();
                    break;

                case 2:
                    show();
                    break;

                case 3:
                    search();
                    break;

                default:
                    sc.close();
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
