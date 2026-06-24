import java.util.Scanner;
import java.util.ArrayList;
public class kisi2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<String> nik = new ArrayList<>();
    static ArrayList<Long> saldo = new ArrayList<>();
    
    static void input() {
        System.out.print("Masukkan Jumlah Data: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {

            System.out.println("==============================");

            System.out.print("Masukkan Nama Nasabah ke-" + (i+1) + ": ");
            nama.add(sc.nextLine());

            System.out.print("Masukkan NIK Nasabah ke-" + (i+1) + ": ");
            nik.add(sc.nextLine());

            System.out.print("Masukkan Saldo Nasabah ke-" + (i+1) + ": ");
            saldo.add(sc.nextLong());

            sc.nextLine();
        }

    }

    static void update() {
        System.out.print("Masukkan Indeks Saldo yang Ingin Dirubah: ");
        int i = sc.nextInt();

        System.out.print("Masukkan Saldo: ");
        long newSaldo = sc.nextLong();

        saldo.set(i, newSaldo);
    }

    static void remove() {
        System.out.println("==============================");

        System.out.print("Masukkan Indeks Nasabah yang Akan Dihapus: ");
        int i = sc.nextInt();

        sc.nextLine();
        
        System.out.println("Anda yakin? (Ya/Tidak)");
        String jawaban = sc.nextLine();

        if (jawaban.equalsIgnoreCase("Ya")) {
            nama.remove(i);
            nik.remove(i);
            saldo.remove(i);
        }
    }

    static void show() {
        System.out.println("===============List Data Nasabah===============");
        
        for (int i = 0; i < nama.size(); i++) {
            System.out.println((i+1) + ".| " + nama.get(i) + " (" + nik.get(i) + "), Saldo = " + saldo.get(i));
        }
    }

    public static void main(String[] args) {
        do {
            System.out.println("===============Menu=============== \n 1. Tambah Nasabah \n 2. Update Saldo Nasabah \n 3. Blokir Akun Nasabah \n 4. Tampilkan Seluruh Data Nasbah \n 5. Keluar");
            System.out.print("Masukkan Menu : ");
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
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
