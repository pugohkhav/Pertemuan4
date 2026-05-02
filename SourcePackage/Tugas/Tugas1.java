import java.util.Scanner;

public class Tugas1 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        float makan1, transport1, belanja1, total1;
        float makan2, transport2, belanja2, total2;
        float makan3, transport3, belanja3, total3;
        float rataRata;
        
        System.out.println("========== HARI KE-1 ==========");
        System.out.print("Makan: ");
        makan1 = input.nextFloat();

        System.out.print("Transport: ");
        transport1 = input.nextFloat();

        System.out.print("Belanja: ");
        belanja1 = input.nextFloat();

        total1 = makan1 + transport1 + belanja1;

        System.out.println("========== HARI KE-2 ==========");
        System.out.print("Makan: ");
        makan2 = input.nextFloat();

        System.out.print("Transport: ");
        transport2 = input.nextFloat();

        System.out.print("Belanja: ");
        belanja2 = input.nextFloat();

        total2 = makan2 + transport2 + belanja2;

        System.out.println("========== HARI KE-3 ==========");
        System.out.print("Makan: ");
        makan3 = input.nextFloat();

        System.out.print("Transport: ");
        transport3 = input.nextFloat();

        System.out.print("Belanja: ");
        belanja3 = input.nextFloat();

        total3 = makan3 + transport3 + belanja3;

        System.out.println("========== Rata-Rata ==========");

        rataRata = (total1 + total2 + total3) / 3;
        
        System.out.println("Total Hari 1: " + total1);
        System.out.println("Total Hari 2: " + total2);
        System.out.println("Total Hari 3: " + total3);
        System.out.println("Rata-rata pengeluaran: " + rataRata);


    }
}