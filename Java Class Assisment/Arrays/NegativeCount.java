// count the negative number in array
import java.util.Scanner;
class NegativeCount{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an Array");
		int n=sc.nextInt();
		System.out.println("Enter elements of an Array");

		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int count=0;
		for(int i=0;i<arr.length-1;i++){
			if(arr[i]<0){
				count++;
			}
		}
		System.out.println("the negative number is : "+count);
	}
}