//find the second largest Number

import java.util.Scanner;
class SecLargest{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a numbers");
		int n=sc.nextInt();
		int largest=0;
		int temp=n;

		while(n!=0){
			int d=n%10;
			if(d>largest){
				largest=d;
			}
			n=n/10;
		}
		System.out.println("Largest Number is : " +largest);
			n=temp;
			int secLarge=0;
			while(n!=0){
				int d=n%10;
				if(d>secLarge && d!=largest){
					secLarge=d;

				}
				n=n/10;
			}
		System.out.println("Second Largest is: "+secLarge);
		
	}
}