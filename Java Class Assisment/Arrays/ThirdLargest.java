// find the largest second & third largest number from an array
import java.util.Scanner;
class ThirdLargest{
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

		int secLarge=0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]>secLarge && arr[i]!=largest){
				secLarge=arr[i];
			}
		}
		System.out.println(secLarge);
		int thirdLarge=0;
		for(int i=0;i<=arr.length-1;i++){
			if(arr[i]>thirdLarge && arr[i]!=largest && arr[i]!=secLarge){
				thirdLarge=arr[i];
			}
		}
		System.out.println(thirdLarge);


	}
}