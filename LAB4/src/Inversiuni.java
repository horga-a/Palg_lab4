import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Inversiuni {


    public static int Inerclaseaza(int[]a,int p,int m,int q){
    int nr=0;
    int k=0;

    int i =p;
    int j=m+1;

    int []c=new int[i+j];

    while(i <= m && j <= q){
        if(a[i]==a[j]){
            c[k++] =a[i++];
            c[k++] =a[j++];
        }
        else if(a[i] < a[j]) {
            c[k++] =a[i++];
        }
        else {
            c[k++] =a[j++];
            nr+=(j-m);
        }
    }

    while (i<=m)
    {
        c[k++] =a[i++];
        nr+=q-m;
    }

    while (j<=q)
        c[k++] =a[j++];

    for(i=p;i<=q;i++)
        a[i]=c[i-p];


return nr;
    }

    public static int NrInversiuni(int[]a,int p,int q) {
        if(p==q)
            return 0;
        int m=(p+q)/2;

        int nr1=NrInversiuni(a,p,m);
        int nr2 = NrInversiuni(a,m+1,q);

        int nr12=Inerclaseaza(a,p,m,q);
        return nr12+nr2+nr1;

    }



    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(new File("inInv.txt"))) {
            while (scanner.hasNextInt()) {
                int n = scanner.nextInt();

                if (n <= 0) {
                    return;
                }

                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = scanner.nextInt();
                }

                NrInversiuni(arr, 0, arr.length - 1);

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("Inversiuni.txt"))) {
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
