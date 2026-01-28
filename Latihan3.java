import java.io.*;

public class Latihan3 {
    public static void main(String[] args)throws Exception {
        // Membuat objek baru
        InputStreamReader keyReader = new InputStreamReader(System.in);
        BufferedReader input = new BufferedReader(keyReader);

        // Deklarasi variabel
        String s1, s2;
        System.out.println("Masukkan String Pertama : ");
        s1 = input.readLine();

        System.out.println("Masukkan String Kedua : ");
        s2 = input.readLine();

        System.out.println("\nHasil Input String: "+ s1 + " " + s2);
    }
}
