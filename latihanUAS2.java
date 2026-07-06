import java.util.Scanner;
import java.util.ArrayList;
public class latihanUAS2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<String> nokamar = new ArrayList<>();
    static ArrayList<Integer> lama = new ArrayList<>();

    static void add() {
        System.out.println("===Tambah Tamu===");
        System.out.print("Masukkan Jumlah Tamu: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan Nama Tamu ke-" + (i+1) + " : ");
            nama.add(sc.nextLine());
            System.out.print("Masukkan Nomor Kamar Tamu ke-" + (i+1) + " : ");
            nokamar.add(sc.nextLine());
            System.out.print("Masukkan Lama Menginap Tamu ke-" + (i+1) + " : ");
            lama.add(sc.nextInt());
            sc.nextLine();
        }
    }

    static void update() {
        System.out.println("===Extend Lama Menginap===");
        System.out.print("Masukkan Indeks Tamu Extend Lama Menginap: ");
        int i = sc.nextInt();
        System.out.print("Masukkan Lama Menginap: ");
        int newLama = sc.nextInt();
        sc.nextLine();
        if (lama.get(i) <= newLama) {
            lama.set(i, newLama);
        } else {
            System.out.println("Tidak Bisa Update Karena Extend Session Harus Lebih dari Sebelumnya!");
        }
    }

    static void remove() {
        System.out.println("===Check Out Tamu===");
        System.out.print("Masukkan Indeks Tamu yang Akan Check Out: ");
        int i = sc.nextInt();
        sc.nextLine();
        nama.remove(i);
        nokamar.remove(i);
        lama.remove(i);
    }

    static void show() {
        System.out.println("===List Tamu===");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println((i+1) + "| " + nama.get(i) + ", No Kamar: " + nokamar.get(i) + ", Lama Menginap: " + lama.get(i));
        }
    }
    public static void main(String[] args) {
        do {
            System.out.println("===Menu===");
            System.out.println("1. Tambah Tamu \n2. Update Lama Menginap \n3. Check Out Tamu \n4. Tampilkan Data \n5. Keluar");
            System.out.print("Masukkan Menu: ");
            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    add();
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
