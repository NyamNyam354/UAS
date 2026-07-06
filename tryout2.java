import java.util.Scanner;
public class tryout2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] pengeluaran = new int[7];
        int total = 0, max = 0, min = 999999999;
        for (int i = 0; i < pengeluaran.length; i++) {
            System.out.print("Pengeluaran hari ke-" + (i+1) + " : ");
            pengeluaran[i] = sc.nextInt();
            total += pengeluaran[i];
        }

        double rata = ((total/7)*100.00)/100.00;
        for (int i = 0; i < pengeluaran.length; i++) {
            if (pengeluaran[i] > max) {
                max = pengeluaran[i];
            }

            if (pengeluaran[i] < min) {
                min = pengeluaran[i];
            }
        }

        int jumlah = 0;
        for (int i = 0; i < pengeluaran.length; i++) {
            if (pengeluaran[i] > 50000) {
                jumlah++;
            }
        }
        
        System.out.println();
        System.out.println("Total Pengeluaran : " + total);
        System.out.println("Rata-rata Pengeluaran : " + rata);
        System.out.println("Pengeluaran Terbesar : " + max);
        System.out.println("Pengeluaran Terkecil : " + min);
        System.out.println("Hari > Rp50000 : " + jumlah);

        sc.close();
    }
}
