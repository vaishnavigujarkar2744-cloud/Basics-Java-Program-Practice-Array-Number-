//find the difference between smallest & largest Number

import java.util.Scanner;
class DiffSmallLarge{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int largest=0,smallest=9;

		while(n!=0){
			int d=n%10;
			if(d<smallest){
				smallest=d;
			}if(d>largest){
				largest=d;
			}
			n=n/10;
		}
		int diff=largest-smallest;
		System.out.println(diff);
	}
}