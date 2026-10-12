import java.util.Arrays;

public class PartIRunner {

    public static void main(String[] args) {

        NumberProcessor processor = new NumberProcessor();

        processor.readNumbers("number.txt");

        System.out.println("Numbers in ascending order: "
                + Arrays.toString(processor.getSortedNumbers()));

        System.out.println("Product: "
                + processor.getProduct());

        System.out.println("Minimum value: "
                + processor.getMinimum());

        System.out.println("Maximum value: "
                + processor.getMaximum());
    }
}
