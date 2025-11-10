
package PBOP5;

import java.util.Scanner;


public class floydtriangle {
    Scanner input = new Scanner(System.in);
    int n = input.nextInt(); 
    int angka = 1;
    public void input(){
        System.out.println("FLOYD TRIANGLE");

        

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(angka + " ");
                angka++;
            }
            System.out.println(); 
        }
    }
}
