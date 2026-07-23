// Write a program to reverse a Arrray
import java.util.Scanner;
class ReverseArr{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println();

		//reverse logic

		int start=0 ,end=arr.length-1;
		while(start<end){
			int c=arr[start];
			arr[start]=arr[end];
			arr[end]=c;
			start++;
			end--;
		}
		for(int i:arr){
			System.out.println(i+ " ");
		}

	}
}