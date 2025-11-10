
package PBOP5;

import java.util.Scanner;


public class Penjumlahan {
    Scanner input = new Scanner(System.in);
    
    int n = 0;

    public void input(){
        System.out.println("PENJUMLAHAN DAN RATA RATA");
    System.out.println("Masukan Angka");
    int angka = input.nextInt();
    for (int i = 1;i <= angka;i++){
            System.out.println("iterasi ke " + i);
            n = n + i;
        }
        System.out.println("Totalnya = " + n);
        System.out.println(n);
        float rata = n / angka;
        System.out.println("Rata-ratanya = " + rata);
        }
} 

    

