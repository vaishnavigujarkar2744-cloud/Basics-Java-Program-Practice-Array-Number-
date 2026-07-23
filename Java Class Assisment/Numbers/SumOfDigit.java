import java.util.Scanner;

class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n >= 1000 && n <= 9999) {
            int sum = 0;

            while (n > 0) {
                sum = sum + (n % 10);
                n = n / 10;
            }

            System.out.println("Sum of digits = " + sum);
        } else {
            System.out.println("Number is not a 4-digit number");
        }

        sc.close();
    }
}