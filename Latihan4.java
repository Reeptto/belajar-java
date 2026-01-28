import java.util.Scanner;

public class Latihan4 {
    public static void main(String[] args) {
        // membuat objek baru
        Scanner input = new Scanner(System.in);

        // deklarasi variabel
        String nama;
        int n2;
        double n1, n3;

        System.out.println("Masukkan Nama Anda :");
        nama = input.nextLine();

        System.out.println("Masukkan Nilai 1: ");
        n1 = input.nextDouble();

        System.out.println("Masukkan Nilai 2: ");
        n2 = input.nextInt();

        n3 = n1 + n2;

        System.out.println("\nNama Anda: " + nama);
        System.out.println("\nNilai Anda: " + n3);
    }
}
