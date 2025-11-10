
package PBOP5;

import java.util.Scanner;


public class terbesarterkecil {
    
    public void input(){
        System.out.println("Terbesar Atau Terkecil");
       Scanner input = new Scanner(System.in);
        int bilangan;
        int terbesar, terkecil;

        System.out.print("Masukkan bilangan ke-1: ");
        bilangan = input.nextInt();
        
        terbesar = bilangan;
        terkecil = bilangan;

        // perulangan dari 2 sampai 10
        for (int i = 2; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilangan = input.nextInt();

            if (bilangan > terbesar) {
                terbesar = bilangan;
            }
            if (bilangan < terkecil) {
                terkecil = bilangan;
            }
        }

        System.out.println("\nBilangan terbesar adalah: " + terbesar);
        System.out.println("Bilangan terkecil adalah: " + terkecil);
    }
}
