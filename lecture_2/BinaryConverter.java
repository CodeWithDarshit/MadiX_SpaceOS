import java.util.Scanner;

public class BinaryConverter {

    static String decimalToBinary(long number) {

        if (number < 0) {
            throw new IllegalArgumentException(
                "Enter a non-negative number."
            );
        }

        if (number == 0) {
            return "0";
        }

        StringBuilder bits = new StringBuilder();

        while (number > 0) {

            long remainder = number % 2;

            bits.append(remainder);

            number = number / 2;
        }

        return bits.reverse().toString();
    }

    static long binaryToDecimal(String binary) {

        if (binary.isEmpty()) {
            throw new IllegalArgumentException(
                "Binary input cannot be empty."
            );
        }

        long value = 0;

        for (char bit : binary.toCharArray()) {

            if (bit != '0' && bit != '1') {
                throw new IllegalArgumentException(
                    "Binary input must contain only 0 and 1."
                );
            }

            value = Math.addExact(
                Math.multiplyExact(value, 2),
                bit - '0'
            );
        }

        return value;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print(
                "Enter a non-negative decimal integer: "
            );

            long decimal = Long.parseLong(
                scanner.nextLine().trim()
            );

            System.out.println(
                "Binary: " + decimalToBinary(decimal)
            );

            System.out.print("Enter a binary number: ");

            String binary = scanner.nextLine().trim();

            System.out.println(
                "Decimal: " + binaryToDecimal(binary)
            );

        } catch (NumberFormatException error) {

            System.out.println(
                "Input error: enter a whole number."
            );

        } catch (IllegalArgumentException error) {

            System.out.println(
                "Input error: " + error.getMessage()
            );

        } catch (ArithmeticException error) {

            System.out.println(
                "Input error: binary value is too large."
            );

        } finally {
            scanner.close();
        }
    }
}