// count the even number from an array
import java.util.Scanner;
class CountEven{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int evencount=0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]%2==0){
				evencount++;
			}
		}
		System.out.println(evencount);

	}
}