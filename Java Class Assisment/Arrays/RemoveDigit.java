//Remove the elements from an Array
import java.util.Scanner;

class RemoveDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int remove = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] != remove) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}