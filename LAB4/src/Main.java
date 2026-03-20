import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        List<Integer> numere = new ArrayList<>();


        try (Scanner scanner = new Scanner(new FileReader("inMS.txt"))) {
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    numere.add(scanner.nextInt());
                } else {
                    scanner.next();
                }

            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        int[] numereArray = numere.stream().mapToInt(Integer::intValue).toArray();

        for (int num : numereArray) {
            System.out.println(num);
        }
    }
}
