import java.util.Scanner;

public class kategoriNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai Anda");
        int nilai = input.nextInt();

        if (nilai >= 96 && nilai <= 100) {
            System.out.println("A");
        } else if (nilai >= 91 && nilai <= 95) {
            System.out.println("A-");
        } else if (nilai >= 86 && nilai <= 90) {
            System.out.println("B+");
        } else if (nilai >= 81 && nilai <= 85) {
            System.out.println("B");
        } else if (nilai >= 75 && nilai <= 80) {
            System.out.println("B-");
        } else if (nilai >= 70 && nilai <= 74) {
            System.out.println("C+");
        } else if (nilai >= 65 && nilai <= 69) {
            System.out.println("C");
        } else if (nilai >= 60 && nilai <= 64) {
            System.out.println("C-");
        } else if (nilai >= 55 && nilai <= 59) {
            System.out.println("D+");
        } else if (nilai >= 0 && nilai <= 54) {
            System.out.println("D");
       
        } else {
            System.out.println("Nilai tidak valid");
            return;
        }

        switch (nilai / 10) {
            case 10:
            case 9:
                System.out.println("Sangat Baik");
                break;
            case 8:
                System.out.println("Baik");
                break;
            case 7:
                System.out.println("Cukup");
                break;
            case 6:
                System.out.println("Kurang");
                break;
            default:
                System.out.println("Sangat Kurang");
        }

    }
}