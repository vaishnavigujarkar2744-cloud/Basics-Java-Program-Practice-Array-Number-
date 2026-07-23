// count the odd number from an array
import java.util.Scanner;
class CountOdd{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int oddcount=0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]%2==1){
				oddcount++;
			}
		}
		System.out.println(oddcount);

	}
}