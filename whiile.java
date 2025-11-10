
package PBOP5;


public class whiile {
    public void tampil() {
         int i = 0;

        System.out.println("Contoh dengan i++ (post-increment):");
        while (i < 5) {
            System.out.println("Nilai i sebelum ditambah: " + i);
            i++; // jadi nilainya ditambah SETELAH dipakai
        }

        int j = 0;
        System.out.println("\nContoh dengan ++j (pre-increment):");
        while (j < 5) {
            ++j; // nilainya ditambah SEBELUM dipakai
            System.out.println("Nilai j setelah ditambah: " + j);
        }
    }
}
