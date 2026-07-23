//Write a program to find third Largest Number

import java.util.Scanner;
class ThirdLargest{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();
		int largest=0;
		int temp=n;

		while(n!=0){
			int d=n%10;
			if(d>largest){
				largest=d;
			}
            n=n/10;
		}
		System.out.println("largest:" +largest);
		n=temp;
		int secLarge=0;
		while(n!=0){
			int d=n%10;
			if(d>secLarge && d!=largest){
				secLarge=d;
			}
			n=n/10;
		}
		System.out.println("Second largest:" +secLarge);
		n=temp;
		int thirdLarge=0;
		while(n!=0){
			int d=n%10;
			if(d>thirdLarge && d!=largest && d!=secLarge){
				thirdLarge=d;
			}
			n=n/10;
		}
		System.out.println("Third largest:" +thirdLarge);
	}
}
