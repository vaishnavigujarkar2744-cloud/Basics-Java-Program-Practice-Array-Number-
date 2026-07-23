//Count even & odd Num
import java.util.Scanner;
class CountEvenOddNum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int evencount=0 , oddcount=0;

		while(n!=0){
			if(n%2==0){
			evencount++;
			}else{
				oddcount++;
			}
			n=n/10;
		}
		System.out.println("Even number count is : "+evencount);
		System.out.println("Odd number count is : "+oddcount);
	}
}