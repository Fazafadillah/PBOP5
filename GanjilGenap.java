
package PBOP5;

import java.util.Scanner;

public class GanjilGenap {
    Scanner input = new Scanner(System.in);
    
    int n = 0;

    
    public void tampil(){
    System.out.println("GANJIL GENAP");
    System.out.println("Masukan Angka");
    int angka = input.nextInt();
    for (int i = 1;i <= angka;i++){
        if(i % 2 == 1){
            System.out.println("iterasi ke " + i);
            n = n + i;
        }
        
        }
    System.out.println("Jumlahnya = " + n);
} 
}
