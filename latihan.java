import java.util.Scanner;
import java.util.ArrayList;
public class latihan {
    
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> nama = new ArrayList<>();
    static ArrayList<Integer> stok = new ArrayList<>();


    static void input() {
        System.out.print("Masukkan Jumlah Barang: ");
        int jumlah = sc.nextInt();

        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan Nama Barang: ");
            nama.add(sc.nextLine());

            System.out.print("Masukkan Jumlah Stok: ");
            stok.add(sc.nextInt());
            
            sc.nextLine();
        }

    }

    static void output() {
        System.out.print("Masukkan Ambang Batas Minimum: ");
        int min = sc.nextInt();
        System.out.println("============================");
        for (int i = 0; i < nama.size(); i++) {
            if (stok.get(i) < min) {
                System.out.println((i+1) + ".| " + nama.get(i) + ", Stok = " + stok.get(i));
            }
        }
        System.out.println("============================");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println((i+1) + ".| " + nama.get(i) + ", Stok = " + stok.get(i));
        }
    }
    
    public static void main(String[] args) {
        input();
        output();
    }
}
