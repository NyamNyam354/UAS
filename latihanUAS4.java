import java.util.Scanner;
import java.util.ArrayList;
public class latihanUAS4 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<String> kode = new ArrayList<>();
    static ArrayList<Integer> stok = new ArrayList<>();

    static void input() {
        System.out.println("===Tambah Barang===");
        System.out.print("Masukkan Jumlah Data: ");
        int data = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < data; i++) {
            System.out.print("Masukkan Nama Barang ke-" + (i+1) + " : ");
            nama.add(sc.nextLine());
            System.out.print("Masukkan Kode Barang ke-" + (i+1) + " : ");
            kode.add(sc.nextLine());
            System.out.print("Masukkan Jumlah Stok: ");
            stok.add(sc.nextInt());
            sc.nextLine();
        }
    }

    static void update() {
        System.out.println("===Update Stok===");
        System.out.print("Masukkan Indeks: ");
        int i = sc.nextInt();
        System.out.print("Masukkan Stok: ");
        int newStok = sc.nextInt();
        stok.set(i, newStok);
        sc.nextLine();
    }

    static void remove() {
        System.out.println("Hapus Barang");
        System.out.print("Masukkan Indeks Barang: ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.print("Anda Yakin (Ya/Tidak)? ");
        String jawab = sc.nextLine();
        if (jawab.equalsIgnoreCase("Ya")) {
            nama.remove(i);
            kode.remove(i);
            stok.remove(i);
        } else {
            System.out.println("Gagal Update");
        }
    }

    static void show() {
        System.out.println("List Barang");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println((i+1) + "| " + nama.get(i) + " (" + kode.get(i) + "), Stok: " + stok.get(i));
        }
    }

    public static void main(String[] args) {
    do {
        System.out.println("===Menu===");
        System.out.println("1. Tambah Barang Baru \n2. Update Stok \n3. Hapus Barang \n4. Tampilkan Seluruh Barang \n5. Keluar");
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
