import java.util.Scanner;

public class Latihan1 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int tugas, uts, uas;
        float realisasi, kehadiran;
        
        System.out.print("input Realisasi: ");
        realisasi = input.nextFloat();

        System.out.print("input kehadiran: ");
        kehadiran = input.nextInt();
        System.out.print("Tugas: ");
        tugas = input.nextInt();
        System.out.print("UTS: ");
        uts = input.nextInt();
        System.out.print("UAS: ");
        uas = input.nextInt();

        float b_kehadiran, b_tugas, b_uts, b_uas, total;

        b_kehadiran = kehadiran / realisasi * 10;

        b_tugas = tugas * 20 / 100;
        b_uts = uts * 30 / 100;
        b_uas = uas * 40 / 100;
        total = b_kehadiran + b_tugas + b_uts + b_uas;

        System.out.println("Kehadiran: " + kehadiran + " Dari Realisasi: " + realisasi);
        System.out.println("Nilai Tugas: " + tugas);
        System.out.println("Nilai UTS: " + uts);
        System.out.println("Nilai UAS: " + uas);
        System.out.println("Total: " + total);

    }
}