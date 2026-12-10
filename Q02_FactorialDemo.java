import java.util.Scanner;

class Factorial {
    private int number;

    public Factorial(int number) {
        this.number = number;
    }

    public long calculate() {
        long fact = 1;
        for (int i = 2; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }
}

public class Q02_FactorialDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            Factorial f = new Factorial(n);
            System.out.println("Factorial of " + n + " = " + f.calculate());
        }
        sc.close();
    }
}
