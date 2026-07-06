import java.util.Scanner;
import java.util.ArrayList;
public class latihanUAS {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<String> nik = new ArrayList<>();
    static ArrayList<Integer> saldo = new ArrayList<>();

    static void input() {
        System.out.println("===Tambah Nasabah===");
        System.out.print("Masukkan Jumlah Nasabah: ");
        int jumlah = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan Nama Nasabah ke-" + (i+1) + " : ");
            nama.add(sc.nextLine());
            System.out.print("Masukkan NIK: " + (i+1) + " : ");
            nik.add(sc.nextLine());
            System.out.print("Masukkan Saldo Nasabah: " + (i+1) + " : ");
            saldo.add(sc.nextInt());
            sc.nextLine();
            System.out.println();
        }
    }

    static void update() {
        System.out.println("===Update Saldo===");
        System.out.print("Masukkan Indeks Saldo yang Ingin Diupdate: ");
        int i = sc.nextInt();
        System.out.print( "Masukkan Update Saldo: ");
        int newSaldo = sc.nextInt();
        sc.nextLine();

        saldo.set(i, newSaldo);
    }

    static void delete() {
        System.out.println("===Hapus Data===");
        System.out.print("Masukkan Indeks Nasabah yang Ingin Dihapus: ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.print("Anda Yakin (Ya/Tidak): ");
        String jawab = sc.nextLine();
        if (jawab.equalsIgnoreCase("Ya")) {
            nama.remove(i);
            nik.remove(i);
            saldo.remove(i);
        }
    }

    static void show() {
        System.out.println("===List Nasabah===");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println((i+1) + "| " + nama.get(i) + ", NIK: " + nik.get(i) + ", Saldo: " + saldo.get(i));
        }
    }
    public static void main(String[] args) {
        do {
            System.out.println("===Menu===");
            System.out.println("1. Tambah Nasabah \n2. Update Saldo \n3. Blokir Akun Nasabah \n4. Tampilkan Seluruh Data Nasabah \n5. Keluar");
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
                    delete();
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
