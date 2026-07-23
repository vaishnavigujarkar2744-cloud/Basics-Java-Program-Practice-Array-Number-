// write a program to print the largest index and second largest number index

import java.util.Scanner;
class LargestIndex{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];

		for(int i=0;i<=arr.length-1;i++){
			arr[i]=sc.nextInt();
		}
		int largest=0 ,seclarge=0;
		for(int i=1;i<arr.length;i++){
			if(arr[i]>arr[largest]){
				seclarge=largest;
				largest=i;

			}else if(arr[i]>arr[seclarge] && i!=largest){
				seclarge=i;
			}
		}
		System.out.println("largest element index is : "+largest);
		System.out.println("second largest element index is : "+seclarge);

	}
}