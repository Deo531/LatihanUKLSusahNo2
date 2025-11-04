import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Ukuran Matriks
        System.out.print("Masukkan Jumlah Baris Matriks : ");
        int baris = input.nextInt();
        System.out.print("Masukkan Jumlah Kolum Matriks : ");
        int kolum = input.nextInt();

        int [][] matriksA = new int[baris][kolum];
        int [][] matriksB = new int[baris][kolum];
        int [][] hasil = new int [baris][kolum];
        
        //input Matriks A
        System.out.println("Masukkan nominal Matriks A : ");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolum; j++){
                System.out.print("Matriks A [" + i + "][" + j + "] : ");
                matriksA[i][j] = input.nextInt();
            }
        }

        //Input Matriks B
        System.out.println("Masukkan nominal Matriks B : ");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolum; j++){
                System.out.print("Matriks B [" + i + "][" + j + "] = ");
                matriksB[i][j] = input.nextInt();
            }
        }

        //Penjumlahan MAtriks
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolum; j++){
                hasil[i][j] = matriksA[i][j] + matriksB[i][j];
            }   
        }

        //Hasil Penjumlahan
        System.out.println("Hasil Penjumlahan Matriks A + B Adalah : ");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolum; j++){
                System.out.print(hasil[i][j] + "\t");
            }
            System.out.println();
        }
        input.close();
    }
}
