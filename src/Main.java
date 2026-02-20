import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        RPNCalculator calculator = new RPNCalculator();

        System.out.println("Enter RPN expression:");
        String input = scanner.nextLine();

        double result = calculator.evaluate(input, true);


        System.out.println("Result: " + result);

        scanner.close();
    }
}
