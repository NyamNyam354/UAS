import java.util.Scanner;
import java.util.ArrayList;

public class latihanUAS3 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> judul = new ArrayList<>();
    static ArrayList<Integer> durasi = new ArrayList<>();

    static void input() {
        System.out.print("Masukkan Jumlah Data: ");
        int jumlah = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan Judul Buku ke-" + (i+1) + " : ");
            judul.add(sc.nextLine());
            System.out.print("Masukkan Durasi Peminjaman ke-" + (i+1) + " : ");
            durasi.add(sc.nextInt());
            sc.nextLine();
        }
    }

    static void update() {
        System.out.println("Perpanjangan Durasi");
        System.out.print("Masukkan Indeks: ");
        int i = sc.nextInt();
        System.out.print("Masukkan Durasi: ");
        int newDurasi = sc.nextInt();
        sc.nextLine();

        if (durasi.get(i) <= newDurasi) {
            durasi.set(i, newDurasi);
        } else {
            System.out.println("Tidak bisa update!");
        }
    }

    static void remove() {
        System.out.println("Kembalikan Buku");
        System.out.print("Masukkan Indeks: ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.print("Anda Yakin (Ya/Tidak): ");
        String jawab = sc.nextLine();

        if (jawab.equalsIgnoreCase("Ya")) {
            judul.remove(i);
            durasi.remove(i);
        }
    }

    static void show() {
        System.out.println("List Peminjaman Buku");
        for (int i = 0; i < judul.size(); i++) {
            System.out.println((i+1) + "| " + judul.get(i) + ", Durasi: " + durasi.get(i));
        }
    }

    public static void main(String[] args) {
        do {
            System.out.println("===Menu===");
            System.out.println("1. Tambah Data Peminjam \n2. Perpanjangan Durasi Pinjam \n3. Kembalikan Buku \n4. Tampilkan Seluruh Data Peminjaman \n5. Keluar");
            System.out.print("Masukkan Menu: ");
            int menu = sc.nextInt();
            sc.nextLine();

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
