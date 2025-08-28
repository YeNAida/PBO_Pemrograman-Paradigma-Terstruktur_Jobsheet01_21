import java.util.Scanner;

public class Kalkulator_22 {

    public static int tambah(int a, int b) {
        return a + b;
    }
    public static int kurang(int a, int b) {
        return a - b;
    }
    public static int kali(int a, int b) {
        return a * b;
    }
    public static int bagi(int a, int b) {
        return a / b;
    }
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);    
        int a;
        int b;
    System.out.print("Masukkan nilai a: ");
        a = input.nextInt();
    System.out.print("Masukkan nilai b: "); 
        b = input.nextInt();
        System.out.println("Hasil Penjumlahan: " + tambah(a, b));
        System.out.println("Hasil Pengurangan: " + kurang(a, b));
        System.out.println("Hasil Perkalian: " + kali(a, b));
        System.out.println("Hasil Pembagian: " + bagi(a, b));
    }
}