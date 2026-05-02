import java.util.Scanner;

public class Latihan2 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        float makan, transport, belanja, total;
        
        System.out.print("Makan: ");
        makan = input.nextFloat();

        System.out.print("Transport: ");
        transport = input.nextFloat();

        System.out.print("Belanja: ");
        belanja = input.nextFloat();

        total = makan + transport + belanja;

        System.out.println("Total = " + total);

        System.out.println("Makan = " + (makan / total) * 100 + "%");
        System.out.println("Transport = " + (transport / total) * 100 + "%");
        System.out.println("Belaja = " + (belanja / total) * 100 + "%");

    }
}