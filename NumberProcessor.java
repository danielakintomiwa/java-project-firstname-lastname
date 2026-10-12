import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class NumberProcessor {

    // Instance variables
    private int[] numbers;
    private int count;

    public NumberProcessor() {
        numbers = new int[20];
        count = 0;
    }

    public void readNumbers(String filename) {

        try {
            Scanner input = new Scanner(new File(filename));

            while (input.hasNext() && count < 20) {

                if (input.hasNextInt()) {

                    int num = input.nextInt();

                    if (num == 0 || num < -100 || num > 100) {
                        System.out.println("Invalid number skipped: " + num);
                    } else {
                        numbers[count] = num;
                        count++;
                    }

                } else {

                    String invalidToken = input.next();
                    System.out.println("Invalid token skipped: "
                            + invalidToken);
                }
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumbers(int[] numbers) {
        this.numbers = numbers;
    }

    public int[] getSortedNumbers() {

        int[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);

        Arrays.sort(sortedNumbers);

        return sortedNumbers;
    }

    public BigInteger getProduct() {

        BigInteger product = BigInteger.ONE;

        for (int num : numbers) {
            product = product.multiply(BigInteger.valueOf(num));
        }

        return product;
    }

    public int getMinimum() {

        int[] sortedNumbers = getSortedNumbers();

        return sortedNumbers[0];
    }

    public int getMaximum() {

        int[] sortedNumbers = getSortedNumbers();

        return sortedNumbers[sortedNumbers.length - 1];
    }
}
