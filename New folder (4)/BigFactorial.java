 import java.util.Scanner;
import java.math.BigInteger;

class BigFactorial {
    public static void main(String[] args) {

        int n;
        BigInteger fact = BigInteger.ONE;

        Scanner input = new Scanner(System.in);

        System.out.print("Input an integer: ");
        n = input.nextInt();

        for (int c = 1; c <= n; c++) {
            fact = fact.multiply(BigInteger.valueOf(c));
        }

        System.out.println("Factorial of " + n + "is" + fact);

        input.close();
    }
}
