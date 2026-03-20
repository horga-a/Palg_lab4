import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;

public class QuickSort {


    public static void QsortRandom(int[] a, int p, int q) {
        if (p < q) {
            Random random = new Random();
            int randomPivotIndex = p + random.nextInt(q - p + 1);
            int pivot = a[randomPivotIndex];
            swap(a, randomPivotIndex, q);
            int i = p - 1;
            for (int j = p; j < q; j++) {
                if (a[j] <= pivot) {
                    i++;
                    swap(a, i, j);
                }
            }
            swap(a, i + 1, q);
            int pivotIndex = i + 1;
            QsortRandom(a, p, pivotIndex - 1);
            QsortRandom(a, pivotIndex + 1, q);
        }
    }
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public static void Qsort(int[]a,int p,int q){

        int i=p;
        int j=q;
        int x=a[(i+j)/2];
        do {
            while (a[i]<x)
                i++;
            while (x<a[j])
                j--;
            if(i<=j) {
                int swap;
                swap = a[i];
                a[i]=a[j];
                a[j]=swap;
                i++;
                j--;
            }


        }while (i<=j);
        if(p<j)
            Qsort(a,p,j);
        if(i<q)
            Qsort(a,i,q);
    }


    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(new File("in.txt"))) {
            while (scanner.hasNextInt()) {
                int n = scanner.nextInt();

                if (n <= 0) {
                    return;
                }

                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = scanner.nextInt();
                }

               // Qsort(arr,0,n-1); Mijlocul
                QsortRandom(arr,0,n-1);


                try (BufferedWriter writer = new BufferedWriter
                        (new FileWriter("outQSrand.txt"))) {
                    for (int value : arr) {
                        writer.write(value + " ");
                    }
                } catch (Exception e) {
                    System.out.println("Error writing to file: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

}
