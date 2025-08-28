import java.util.Scanner;

public class Kalkulator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nilai a: ");
        int a = input.nextInt();
        System.out.print("Masukkan nilai b: ");   
        int b = input.nextInt();
        System.out.print("Pilih Operasi (+, -, *, /): ");
        char operator = input.next().charAt(0);
        int result;
        switch (operator) {
            case '+':
                result = a + b;
                System.out.println("Hasil Penjumlahan: " + result);
                break;
            case '-':
                result = a - b;
                System.out.println("Hasil Pengurangan: " + result);
                break;
            case '*':
                result = a * b;
                System.out.println("Hasil Perkalian: " + result);
                break;
            case '/':
                if (b != 0) {
                    result = a / b;
                    System.out.println("Hasil Pembagian: " + result);
                } else {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
                }
                break;
            default:
                System.out.println("Error: Operator tidak valid.");
                break;
        }
    }
}