import java.util.Scanner;
import java.util.ArrayList;

public class reservasiHotel {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<String> nokamar = new ArrayList<>();
    static ArrayList<Integer> lama = new ArrayList<>();

    static void input() {
        System.out.println("Tambah Tamu");
        System.out.print("Masukkan Jumlah Data: ");
        int data = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < data; i++) {
            System.out.print("Masukkan Nama Tamu ke-" + i + ": ");
            nama.add(sc.nextLine());
            System.out.print("Masukkan Nomor Kamar ke-" + i + ": ");
            nokamar.add(sc.nextLine());
            System.out.print("Masukkan Lama Menginap ke-" + i + " (Hari): ");
            lama.add(sc.nextInt());
            sc.nextLine();
            System.out.println();
        }
        
    }

    static void update() {
        System.out.println("Update Lama Menginap");
        System.out.print("Masukkan Indeks Tamu: ");
        int i = sc.nextInt();
        int lamanew = 0;
        do {
            System.out.print("Masukkan Lama Menginap untuk Indeks Tamu ke-" + i + " (Hari): ");
            lamanew = sc.nextInt();
            if (lamanew <= lama.get(i)) {
                System.out.println("Update Gagal");
            } else {
                System.out.println("Update Berhasil");
            }
        } while (lamanew <= lama.get(i));
        lama.set(i, lamanew);
        sc.nextLine();
    }

    static void remove() {
        System.out.println("Check Out Tamu");
        System.out.print("Masukkan Indeks Tamu Check Out: ");
        nama.remove(sc.nextInt());
        sc.nextLine();
    }

    static void show() {
        System.out.println("Daftar Tamu");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println(i + ".| " + nama.get(i) + ", Nomor Kamar: " + nokamar.get(i) + ", Lama Menginap: " + lama.get(i));
        }
    }

    public static void main(String[] args) {
        do {
            System.out.println("===============MENU===============");
            System.out.println(
                    "1. Tambah Tamu \n2. Update Lama Menginap \n3. Check Out Tamu \n4. Tampilkan Data \n5. Keluar \n==================================");
            System.out.print("Masukkan Menu: ");
            int menu = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (menu) {
                case 1:
                    input();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    remove();
                    break;
                case 4:
                    show();
                    break;
                default:
                    sc.close();
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}