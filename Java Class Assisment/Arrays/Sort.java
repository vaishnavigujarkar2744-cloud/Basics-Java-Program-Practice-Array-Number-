// write a program to sort the Array elements
import java.util.Scanner;
import java.util.Arrays;
class Sort{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int[] arr2=arr.clone();
		Arrays.sort(arr2);
		for(int i=0;i<=arr2.length-1;i++){
			System.out.print(arr2[i]+ " ");
		}
	}
}