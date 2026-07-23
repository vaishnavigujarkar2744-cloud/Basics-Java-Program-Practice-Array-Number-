// Searching the Number
import java.util.Scanner;
class SearchingNum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int search=sc.nextInt();
		int count=0;

		while(n!=0){
			int d=n%10;
			if(d==search){
				count++;
			}
			n=n/10;
		}
		System.out.println(count);
	}
}