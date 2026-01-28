import java.io.*;

public class Latihan2 {
    public static void main(String[] args) {
        String kata = "";
        boolean akhir = false;
        int huruf;

        System.out.println("Masukkan Kata-Kata Anda: ");

        while (!akhir) {
            try {
                huruf = System.in.read();
                if (huruf < -1 || huruf == '\n')
                    akhir = true;
                kata = kata + (char) huruf;
            } catch (Exception e) {
                System.err.println("Ada Kesalahan");
                akhir = true;
            }
        }

        System.out.println("Kalimat yang anda ketikkan = " + kata);
    }
}
