import java.util.Scanner;
public class MahasiswaDemo06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MahasiswaBerprestasi06 list = new MahasiswaBerprestasi06();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData mahasiswa ke-" + (i + 1));
            System.out.print("NIM   : ");
            String nim = sc.nextLine();
            System.out.print("Nama  : ");
            String nama = sc.nextLine();
            System.out.print("Kelas : ");
            String kelas = sc.nextLine();
            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();
            Mahasiswa06 m = new Mahasiswa06(nim, nama, kelas, ipk);
            list.tambah(m);
        }
        list.tampil();

        System.out.println("--------------------------------");
        System.out.println("Pencarian Data ");
        System.out.println("--------------------------------");
        System.out.print("Masukkan IPK Mahasiswa yang dicari: ");
        double cari = sc.nextDouble();

        System.out.println("Menggunakan sequential searching");
        int posisi = list.sequentialSearching(cari);
        list.tampilPosisi(cari, posisi);
        list.tampilDataSearch(cari, posisi);

        list.bubbleSort();

        System.out.println("--------------------------------");
        System.out.println("Pencarian Data Binary");
        System.out.println("--------------------------------");
        System.out.print("Masukkan IPK mahasiswa yang dicari: ");
        double cari2 = sc.nextDouble();

        System.out.println("Menggunakan Binary Search");
        System.out.println("-------------------------------");

        int posisi2 = list.findBinarySearch(cari2, 0, jumlah - 1);
        list.tampilPosisi(cari2, posisi2);
        list.tampilDataSearch(cari2, posisi2);

        sc.close();
    }
}