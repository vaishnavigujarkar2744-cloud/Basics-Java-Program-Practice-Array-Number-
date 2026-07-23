// check the number is pallindrome or not
import java.util.Scanner;
class PallindromeNum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rev=0;
		int temp=n;

		while(n!=0){
			int d=n%10;
			rev=rev*10+d;
			n=n/10;
		}
		if(temp==rev){
			System.out.println("Pallindrome");
		}else{
			System.out.println("Not Pallindrome");
		}
	}
}