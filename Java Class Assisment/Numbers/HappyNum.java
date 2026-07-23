import java.util.Scanner;
class HappyNum{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;

		while(n>=10){
			s=0;

		while(n!=0){
			int d=n%10;
			s=s+d*d;
			n=n/10;
		}
		n=s;
	}
		if(n==1){
			System.out.println("Happy Number");
		}else{
			System.out.println("Not Happy Number");
		}

	}
}