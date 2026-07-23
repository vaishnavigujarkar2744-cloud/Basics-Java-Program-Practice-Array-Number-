//Write a program to check the number armstrong & not armstrong

import java.util.Scanner;
class ArmStrongNum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int count=0;

		while(n!=0){
			count++;
			n=n/10;
		}
		int s=0;
		n=temp;
		while(n!=0){
			int d=n%10;
			s=s+(int)Math.pow(d,count);
			n=n/10;
		}
		if(s==temp){
			System.out.println("Armstrong");
		}else{
			System.out.println("Not Armstrong");
		}
	}
}