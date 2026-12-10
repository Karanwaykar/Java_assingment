import java.util.Scanner;

class Sum {
    private int number;

    public Sum(int number) {
        this.number = number;
    }

    public int calculateSum() {
        int temp = Math.abs(number);
        int sum = 0;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return sum;
    }
}

public class Q01_SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Sum obj = new Sum(num);
        System.out.println("Sum of digits of " + num + " = " + obj.calculateSum());
        sc.close();
    }
}
