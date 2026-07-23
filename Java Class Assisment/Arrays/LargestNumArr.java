// find the largest number from an array
import java.util.Scanner;
class LargestNumArr{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int largest=0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]>largest){
				largest=arr[i];
			}
		}
		System.out.println(largest);

	}
}